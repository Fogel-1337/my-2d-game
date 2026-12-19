
package main;

import object.OBJ_Boots;
import object.OBJ_Chest;
import object.OBJ_Door;
import object.OBJ_Key;

public class AssetSetter {

    GamePanel gp;

    public AssetSetter(GamePanel gp) {
        this.gp = gp;
    }
    public void setObject() {
        // Key 1: hidden in the northwest forest
        gp.obj[0] = new OBJ_Key(gp);
        gp.obj[0].worldX = 5 * gp.tileSize;
        gp.obj[0].worldY = 6 * gp.tileSize;

        // Key 2: on the sandy beach south of the pond in the southwest
        gp.obj[1] = new OBJ_Key(gp);
        gp.obj[1].worldX = 10 * gp.tileSize;
        gp.obj[1].worldY = 42 * gp.tileSize;

        // Key 3: on the sandy beach below the lake in the northeast
        gp.obj[2] = new OBJ_Key(gp);
        gp.obj[2].worldX = 38 * gp.tileSize;
        gp.obj[2].worldY = 17 * gp.tileSize;

        // Door 1: temple entrance (west side of the outer wall)
        gp.obj[3] = new OBJ_Door(gp);
        gp.obj[3].worldX = 27 * gp.tileSize;
        gp.obj[3].worldY = 34 * gp.tileSize;

        // Door 2: middle ring (east side), walk around the outer corridor to reach it
        gp.obj[4] = new OBJ_Door(gp);
        gp.obj[4].worldX = 41 * gp.tileSize;
        gp.obj[4].worldY = 34 * gp.tileSize;

        // Door 3: inner sanctum (west side), walk around the inner corridor to reach it
        gp.obj[5] = new OBJ_Door(gp);
        gp.obj[5].worldX = 31 * gp.tileSize;
        gp.obj[5].worldY = 34 * gp.tileSize;

        // Chest: far end of the inner sanctum
        gp.obj[6] = new OBJ_Chest(gp);
        gp.obj[6].worldX = 38 * gp.tileSize;
        gp.obj[6].worldY = 34 * gp.tileSize;

        // Boots: just off path southwest of the spawn point
        gp.obj[7] = new OBJ_Boots(gp);
        gp.obj[7].worldX = 18 * gp.tileSize;
        gp.obj[7].worldY = 24 * gp.tileSize;
    }
}