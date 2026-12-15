package main;

import object.OBJ_Chest;
import object.OBJ_Door;
import object.OBJ_Key;

public class AssetSetter {

    GamePanel gp;

    public AssetSetter(GamePanel gp) {
        this.gp = gp;
    }
    public void setObject() {
        // Key1: inside the ruin
        gp.obj[0] = new OBJ_Key();
        gp.obj[0].worldX = 33 * gp.tileSize;
        gp.obj[0].worldY = 34 * gp.tileSize;

        // Key2: by the sandy beach south of the dam in the southwest
        gp.obj[1] = new OBJ_Key();
        gp.obj[1].worldX = 10 * gp.tileSize;
        gp.obj[1].worldY = 42 * gp.tileSize;

        // Key 3: the sandy beach under the lake in the northeast
        gp.obj[2] = new OBJ_Key();
        gp.obj[2].worldX = 38 * gp.tileSize;
        gp.obj[2].worldY = 17 * gp.tileSize;

        // Doors: three in a row in front of the vault in the ruin
        gp.obj[3] = new OBJ_Door();
        gp.obj[3].worldX = 35 * gp.tileSize;
        gp.obj[3].worldY = 33 * gp.tileSize;

        gp.obj[4] = new OBJ_Door();
        gp.obj[4].worldX = 36 * gp.tileSize;
        gp.obj[4].worldY = 33 * gp.tileSize;

        gp.obj[5] = new OBJ_Door();
        gp.obj[5].worldX = 37 * gp.tileSize;
        gp.obj[5].worldY = 33 * gp.tileSize;

        // Coffin: inside the vault behind the doors
        gp.obj[6] = new OBJ_Chest();
        gp.obj[6].worldX = 36 * gp.tileSize;
        gp.obj[6].worldY = 31 * gp.tileSize;

    }
}
