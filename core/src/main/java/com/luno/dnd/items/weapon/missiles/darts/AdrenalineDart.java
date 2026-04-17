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

package com.luno.dnd.items.weapon.missiles.darts;

import com.luno.dnd.actors.Char;
import com.luno.dnd.actors.buffs.Adrenaline;
import com.luno.dnd.actors.buffs.Buff;
import com.luno.dnd.actors.buffs.Cripple;
import com.luno.dnd.actors.hero.Hero;
import com.luno.dnd.sprites.ItemSpriteSheet;

public class AdrenalineDart extends TippedDart {
	
	{
		image = ItemSpriteSheet.ADRENALINE_DART;
	}

	@Override
	public int damageRoll(Char owner) {
		if (owner instanceof Hero) {
			if (((Hero) owner).attackTarget().alignment == owner.alignment){
				return 0; //does not deal damage to allies
			}
		}
		return super.damageRoll(owner);
	}

	@Override
	public int proc(Char attacker, Char defender, int damage) {

		if (processingChargedShot && defender == attacker) {
			//do nothing to the hero when processing charged shot
		} else if (attacker.alignment == defender.alignment){
			Buff.prolong( defender, Adrenaline.class, Adrenaline.DURATION);
		} else {
			Buff.prolong( defender, Cripple.class, Cripple.DURATION/2);
		}
		
		return super.proc(attacker, defender, damage);
	}
}
