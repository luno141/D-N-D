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

package com.luno.dnd.actors.buffs;

import com.luno.dnd.actors.hero.Hero;
import com.luno.dnd.actors.hero.HeroClass;
import com.luno.dnd.scenes.GameScene;
import com.luno.dnd.sprites.HeroSprite;
import com.luno.dnd.ui.BuffIndicator;
import com.luno.watabou.utils.Bundle;
import com.luno.watabou.utils.Random;

public class HeroDisguise extends FlavourBuff {

	{
		announced = true;
	}

	private HeroClass cls = null;

	public static float DURATION = 1000f;

	public HeroClass getDisguise(){
		return cls;
	}

	@Override
	public int icon() {
		return BuffIndicator.DISGUISE;
	}

	@Override
	public float iconFadePercent() {
		return Math.max(0, (DURATION - visualcooldown()) / DURATION);
	}

	@Override
	public void fx(boolean on) {
		if (target instanceof Hero && target.sprite instanceof HeroSprite){
			if (cls == null) {
				do {
					cls = Random.oneOf(HeroClass.values());
				} while (cls == ((Hero) target).heroClass);
			}

			if (on) ((HeroSprite)target.sprite).disguise(cls);
			else    ((HeroSprite)target.sprite).disguise(((Hero) target).heroClass);
			GameScene.updateAvatar();
		}
	}

	private static final String CLASS = "class";

	@Override
	public void storeInBundle(Bundle bundle) {
		super.storeInBundle(bundle);
		bundle.put(CLASS, cls);
	}

	@Override
	public void restoreFromBundle(Bundle bundle) {
		super.restoreFromBundle(bundle);
		cls = bundle.getEnum(CLASS, HeroClass.class);
	}
}
