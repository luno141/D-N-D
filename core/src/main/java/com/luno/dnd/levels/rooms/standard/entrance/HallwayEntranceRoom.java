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

package com.luno.dnd.levels.rooms.standard.entrance;

import com.luno.dnd.levels.Level;
import com.luno.dnd.levels.Terrain;
import com.luno.dnd.levels.features.LevelTransition;
import com.luno.dnd.levels.painters.Painter;
import com.luno.dnd.levels.rooms.standard.HallwayRoom;
import com.luno.watabou.utils.Point;

public class HallwayEntranceRoom extends HallwayRoom {

	@Override
	public boolean isEntrance() {
		return true;
	}

	@Override
	public void paint(Level level) {
		super.paint(level);

		int entrance = -1;
		for ( Point p : getPoints()){
			if (level.map[level.pointToCell(p)] == Terrain.STATUE_SP
				|| level.map[level.pointToCell(p)] == Terrain.REGION_DECO_ALT){
				entrance = level.pointToCell(p);
				break;
			}
		}
		Painter.set( level, entrance, Terrain.ENTRANCE_SP );
		level.transitions.add(new LevelTransition(level, entrance, LevelTransition.Type.REGULAR_ENTRANCE));

	}
}
