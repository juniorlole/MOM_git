package be.ac.umons.sgl.mom.Maps;

import be.ac.umons.sgl.mom.Dialog.Dialog;
import be.ac.umons.sgl.mom.Entities.GraphicEnnemy;
import be.ac.umons.sgl.mom.Entities.GraphicFriends;
import be.ac.umons.sgl.mom.Entities.GraphicItem;
import be.ac.umons.sgl.mom.item.WeaponItem;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.MapObjects;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.math.Rectangle;
import java.util.ArrayList;
import java.util.HashMap;


public class Maps {

    protected String mapName;
    protected TiledMap currentMap;
    protected TmxMapLoader mapLoader;
    protected OrthogonalTiledMapRenderer renderer;
    protected ArrayList<Rectangle> collisions;
    protected ArrayList<GraphicFriends> friends = new ArrayList<>();
    protected ArrayList<GraphicEnnemy> ennemies = new ArrayList<>();
    protected HashMap<Rectangle, String> changeMap;
    protected ArrayList<Rectangle> changeMap2;
    protected HashMap<String, Rectangle> entreMap = new HashMap<>();
    protected ArrayList<GraphicItem> itemsMaps = new ArrayList<>();
    protected Dialog dialog;
    protected Dialog dialog2;


    public Maps(String mapName) {

        this.mapName = mapName;


        mapLoader = new TmxMapLoader();
        currentMap = mapLoader.load("Maps/"+mapName+".tmx");
        renderer = new OrthogonalTiledMapRenderer(currentMap);

        MapLayer collisionObjectLayer = (MapLayer) currentMap.getLayers().get("Collisions");
        MapObjects objects = collisionObjectLayer.getObjects();

        collisions = new ArrayList<>();

        changeMap = new HashMap<>();

        changeMap2 = new ArrayList<>();

        dialog = new Dialog();

        dialog2 = new Dialog();

        dialog.getPhrase().add("Salut Frangin");
        dialog.getPhrase().add("Comment tu vas");
        dialog.getPhrase().add("Moi ca va");
        dialog.getPhrase().add("Cool parce que je m'en branle");
        dialog.getPhrase().add("Cool parce que je m'en branle");
        dialog.getPhrase().add("Cool parce que je m'en branle");
        dialog.getPhrase().add("Cool parce que je m'en branle");

        dialog2.getPhrase().add("Sfhfhjef");
        dialog2.getPhrase().add("Cdedjedke");
        dialog2.getPhrase().add("djneddnejd");
        dialog2.getPhrase().add("dedededd");
        dialog2.getPhrase().add("szssszse");
        dialog2.getPhrase().add("cecrvr");
        dialog2.getPhrase().add("frfrfrfr");

        itemsMaps.add(new GraphicItem(60 * 16, 66 * 16, new WeaponItem("Sword - diamond", 3)));
        itemsMaps.add(new GraphicItem(56 * 16, 66 * 16, new WeaponItem("Sword - emerald", 3)));
        itemsMaps.add(new GraphicItem(52 * 16, 66 * 16, new WeaponItem("Sword - iron", 3)));
        itemsMaps.add(new GraphicItem(48 * 16, 66 * 16, new WeaponItem("Sword - ruby", 3)));
        itemsMaps.add(new GraphicItem(44 * 16, 66 * 16, new WeaponItem("Sword - wooden", 3)));
        itemsMaps.add(new GraphicItem(40 * 16, 66 * 16, new WeaponItem("Sword - ruby", 3)));
        itemsMaps.add(new GraphicItem(36 * 16, 66 * 16, new WeaponItem("Sword - ruby", 3)));


        //friends.add(new GraphicFriends(48, 48, new Friendly("Nicolas", dialog)));
        //friends.add(new GraphicFriends(41*16, 64*16, new Friendly( "Nicolas", dialog2)));


        for (RectangleMapObject rectangleObject : objects.getByType(RectangleMapObject.class)) {

            Rectangle rectangle = rectangleObject.getRectangle();
            collisions.add(rectangle);

        }

        MapLayer mapChangeObjectLayer = (MapLayer) currentMap.getLayers().get("Teleport");
        MapObjects mapChangeObjects = mapChangeObjectLayer.getObjects();

        for (RectangleMapObject rectangleObject : mapChangeObjects.getByType(RectangleMapObject.class)) {

            Rectangle rectangle = rectangleObject.getRectangle();
            changeMap2.add(rectangle);
            changeMap.put(rectangle, rectangleObject.getName());

        }


        MapLayer entreLayer = (MapLayer) currentMap.getLayers().get("Entre");
        MapObjects entreObjects = entreLayer.getObjects();

        for (RectangleMapObject rectangleObject : entreObjects.getByType(RectangleMapObject.class)) {

            Rectangle rectangle = rectangleObject.getRectangle();
            entreMap.put(rectangleObject.getName(), rectangle);

        }

    }

    public void render(OrthographicCamera camera){
        renderer.setView(camera);
        renderer.render();
    }

    public void draw(SpriteBatch batch){
        for(GraphicFriends friend : friends){
            friend.draw(batch);
        }
        for(GraphicEnnemy ennemy : ennemies){
            ennemy.draw(batch);
        }
        for(GraphicItem item : itemsMaps){
            item.draw(batch);
        }
    }

    public void update(float delta){
        for(GraphicEnnemy ennemy : ennemies){
            ennemy.update(delta);
        }
    }

    public ArrayList<Rectangle> getCollisions() {
        return collisions;
    }

    public ArrayList<GraphicFriends> getFriends() {
        return friends;
    }

    public ArrayList<Rectangle> getChangeMap2() {
        return changeMap2;
    }

    public HashMap<Rectangle, String> getChangeMap() {
        return changeMap;
    }

    public ArrayList<GraphicEnnemy> getEnnemies() {
        return ennemies;
    }

    public HashMap<String, Rectangle> getEntreMap() {
        return entreMap;
    }

    public String getMapName() {
        return mapName;
    }

    public ArrayList<GraphicItem> getItemsMaps() {
        return itemsMaps;
    }

    public TiledMap getCurrentMap() {
        return currentMap;
    }
}
