import java.util.HashMap;
import java.util.ArrayList;

public class StorageFacility {

    private HashMap<String, ArrayList<String>> storage;

    public StorageFacility() {
        storage = new HashMap<String, ArrayList<String>>();
    }

    public void add(String unit, String item) {
        storage.putIfAbsent(unit, new ArrayList<String>());

        storage.get(unit).add(item);
    }

    public ArrayList<String> contents(String storageUnit) {
        return storage.getOrDefault(storageUnit, new ArrayList<String>());
    }

    public void remove(String storageUnit, String item) {
        int gauge = 0;

        if (storage.get(storageUnit).contains(item)) {
            ArrayList<String> thisItem = storage.get(storageUnit);
            if (thisItem.contains(item)) {
                thisItem.remove(item);
            }

            if (thisItem.isEmpty()) {
                gauge = 1;
            }
        }

        if (gauge == 1) {
            storage.remove(storageUnit);
        }
    }

    public ArrayList<String> storageUnits() {
        ArrayList<String> list = new ArrayList<String>();

        for (String thisUnit : storage.keySet()) {
            ArrayList<String> temp = storage.get(thisUnit);
            if (temp.size() > 0) {
                list.add(thisUnit);
            }
        }

        return list;
    }
}
