/*
 * Pixel Dungeon
 * Copyright (C) 2012-2015 Oleg Dolya
 *
 * Luno Dungeon
 * Copyright (C) 2014-2026 Luno
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>
 */

package com.luno.dnd.items.quest;

import com.luno.dnd.Assets;
import com.luno.dnd.Dungeon;
import com.luno.dnd.actors.buffs.Buff;
import com.luno.dnd.actors.hero.Hero;
import com.luno.dnd.items.Item;
import com.luno.dnd.items.armor.ClassArmor;
import com.luno.dnd.items.artifacts.Artifact;
import com.luno.dnd.items.rings.Ring;
import com.luno.dnd.items.wands.Wand;
import com.luno.dnd.items.weapon.melee.MeleeWeapon;
import com.luno.dnd.levels.Level;
import com.luno.dnd.levels.VaultLevel;
import com.luno.dnd.levels.features.LevelTransition;
import com.luno.dnd.scenes.InterlevelScene;
import com.luno.dnd.sprites.ItemSpriteSheet;
import com.luno.dnd.ui.QuickSlotButton;
import com.luno.watabou.noosa.Game;
import com.luno.watabou.noosa.audio.Sample;
import com.luno.watabou.utils.Bundle;

import java.util.ArrayList;

public class EscapeCrystal extends Item {

	{
		image = ItemSpriteSheet.ESCAPE;

		unique = true;

		defaultAction = AC_USE;
	}

	public static final String AC_USE = "USE";

	@Override
	public ArrayList<String> actions(Hero hero) {
		ArrayList<String> actions = super.actions( hero );
		actions.add(AC_USE);
		return actions;
	}

	@Override
	public void execute( final Hero hero, String action ) {

		super.execute(hero, action);

		if (action.equals( AC_USE )) {

			if (Dungeon.depth > 15 && Dungeon.depth < 20 && Dungeon.branch == 1 && Dungeon.level instanceof VaultLevel){

				Sample.INSTANCE.play(Assets.Sounds.TELEPORT);

				//for full release this will remove any non revive persists buff, but for now just do item buffs
				for (Buff b : hero.buffs()){
					if (b instanceof Wand.Charger
							|| b instanceof Artifact.ArtifactBuff
							|| b instanceof Ring.RingBuff
							//not melee charger, Duelist should retain her charge count
							|| b instanceof ClassArmor.Charger){
						b.detach();
					}
				}

				restoreHeroBelongings(hero);
				hero.updateHT( false );

				Level.beforeTransition();
				InterlevelScene.curTransition = new LevelTransition(Dungeon.level,
						hero.pos,
						LevelTransition.Type.BRANCH_ENTRANCE,
						Dungeon.depth,
						0,
						LevelTransition.Type.BRANCH_EXIT);
				InterlevelScene.mode = InterlevelScene.Mode.ASCEND;
				Game.switchScene( InterlevelScene.class );
				detachAll(hero.belongings.backpack);

			}

		}

	}

	public static String BELONGINGS = "belongings";
	public static String QUICKSLOTS = "quickslots";
	public static String GOLD       = "gold";
	public static String ENERGY     = "energy";

	public void storeHeroBelongings( Hero hero ){
		storedItems = new Bundle();

		Bundle belongings = new Bundle();
		hero.belongings.storeInBundle(belongings);
		storedItems.put(BELONGINGS, belongings);

		Bundle quickslots = new Bundle();
		Dungeon.quickslot.storePlaceholders(quickslots);
		storedItems.put(QUICKSLOTS, quickslots);

		storedItems.put(GOLD, Dungeon.gold);
		storedItems.put(ENERGY, Dungeon.energy);

		Dungeon.quickslot.reset();
		QuickSlotButton.reset();
		Dungeon.gold = Dungeon.energy = 0;
		hero.belongings.clear();
	}

	public void restoreHeroBelongings( Hero hero ){
		hero.belongings.clear();

		Dungeon.quickslot.reset();
		Dungeon.quickslot.restorePlaceholders(storedItems.getBundle(QUICKSLOTS));
		QuickSlotButton.reset();

		Dungeon.hero.belongings.restoreFromBundle(storedItems.getBundle(BELONGINGS));

		Dungeon.gold = storedItems.getInt(GOLD);
		Dungeon.energy = storedItems.getInt(ENERGY);

		storedItems = null;
	}

	@Override
	public boolean isUpgradable() {
		return false;
	}

	@Override
	public boolean isIdentified() {
		return true;
	}

	public Bundle storedItems;

	public static String STORED_ITEMS = "stored_items";

	@Override
	public void storeInBundle(Bundle bundle) {
		super.storeInBundle(bundle);
		bundle.put(STORED_ITEMS, storedItems);
	}

	@Override
	public void restoreFromBundle(Bundle bundle) {
		super.restoreFromBundle(bundle);
		storedItems = bundle.getBundle(STORED_ITEMS);
	}
}
