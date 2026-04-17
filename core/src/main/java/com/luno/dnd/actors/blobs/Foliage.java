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

package com.luno.dnd.actors.blobs;

import com.luno.dnd.Dungeon;
import com.luno.dnd.actors.buffs.Buff;
import com.luno.dnd.actors.buffs.Shadows;
import com.luno.dnd.actors.hero.Hero;
import com.luno.dnd.effects.BlobEmitter;
import com.luno.dnd.effects.particles.ShaftParticle;
import com.luno.dnd.journal.Notes;
import com.luno.dnd.levels.Level;
import com.luno.dnd.levels.Terrain;
import com.luno.dnd.messages.Messages;
import com.luno.dnd.scenes.GameScene;
import com.luno.watabou.utils.PathFinder;

public class Foliage extends Blob {

	@Override
	public Notes.Landmark landmark() {
		return Notes.Landmark.GARDEN;
	}

	@Override
	protected void evolve() {

		int[] map = Dungeon.level.map;
		
		boolean seen = false;

		Fire fire = (Fire)Dungeon.level.blobs.get( Fire.class );

		int cell;
		for (int i = area.left; i < area.right; i++) {
			for (int j = area.top; j < area.bottom; j++) {
				cell = i + j*Dungeon.level.width();
				if (cur[cell] > 0) {

					off[cell] = cur[cell];
					volume += off[cell];

					if (map[cell] == Terrain.EMBERS) {
						//only turn terrain into grass if no fire is adjacent to it
						boolean valid = true;
						if (fire != null && fire.volume > 0) {
							for (int k : PathFinder.NEIGHBOURS9) {
								if (fire.cur[cell + k] > 0){
									valid = false;
								}
							}
						}
						if (valid) {
							Level.set(cell, Terrain.GRASS);
							GameScene.updateMap(cell);
						}
					}

					seen = seen || Dungeon.level.visited[cell];

				} else {
					off[cell] = 0;
				}
			}
		}
		
		Hero hero = Dungeon.hero;
		if (hero.isAlive() && cur[hero.pos] > 0) {
			Shadows s = Buff.affect( hero, Shadows.class );
			if (s != null){
				s.prolong();
			}
		}
	}
	
	@Override
	public void use( BlobEmitter emitter ) {
		super.use( emitter );
		emitter.start( ShaftParticle.FACTORY, 0.9f, 0 );
	}
	
	@Override
	public String tileDesc() {
		return Messages.get(this, "desc");
	}
}
