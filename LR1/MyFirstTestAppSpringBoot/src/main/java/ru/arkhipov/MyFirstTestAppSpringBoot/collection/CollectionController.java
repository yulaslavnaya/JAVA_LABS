package ru.arkhipov.MyFirstTestAppSpringBoot.collection;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@RestController
public class CollectionController {
    private List<String> stringList = null;
    private HashMap<Integer, String> stringMap = null;
    private int counter = 0; // Счетчик для генерации ключей

    @GetMapping("/update-array")
    public List<String> updateArrayList(@RequestParam String s) {
        if (stringList == null) {
            stringList = new ArrayList<>();
        }
        stringList.add(s);
        return stringList;
    }

    @GetMapping("/show-array")
    public List<String> showArrayList() {
        return stringList;
    }


    @GetMapping("/update-map")
    public HashMap<Integer, String> updateHashMap(@RequestParam String s) {
        if (stringMap == null) {
            stringMap = new HashMap<>();
        }
        counter++;
        stringMap.put(counter, s);
        return stringMap;
    }

    @GetMapping("/show-map")
    public HashMap<Integer, String> showHashMap() {
        return stringMap;
    }

    @GetMapping("/show-all-length")
    public String showAllLength() {
        int mapSize = (stringMap == null) ? 0 : stringMap.size();
        int listSize = (stringMap == null) ? 0 : stringList.size();

        if (mapSize == 0 && listSize == 0) {
            return "В ArrayList и HashMap нет элементов :(";
        }

        return String.format(
            "Количество элементов:\nHashMap: %d\n, ArrayList: %d",
            mapSize,
            listSize
        );
    }
}
