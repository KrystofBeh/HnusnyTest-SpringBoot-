package org.example.springtest;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

@RestController
public class TestController {

    List<Zeme> zeme =  new ArrayList<Zeme>();

    @GetMapping("/year/{year}")
    public List<Zeme> year(@PathVariable int year, @RequestParam(required = false) String continent) {
        load();

        //System.out.println(continent);

        List<Zeme> list = new ArrayList<>();
        for (Zeme z : zeme){
            if (z.getYear() == year){
                list.add(z);
            }
        }

        List<Zeme> removeList =  new ArrayList<>();
        if (!continent.isEmpty()) {
            for (Zeme zeme : list){
                if (!zeme.getContinent().equalsIgnoreCase(continent)){
                    removeList.add(zeme);
                }
            }
            list.removeAll(removeList);
        }
        return list;


    }


    @GetMapping("/continent/{continent}/stats")
    public SumZeme stats(@PathVariable String continent, @RequestParam int year) {
        load();

        SumZeme sumZeme = new SumZeme();
        sumZeme.setContinent(continent);
        sumZeme.setYear(year);

        List<Zeme> list = new ArrayList<>();
        for(Zeme z : zeme){
            if (z.getContinent().equalsIgnoreCase(continent) && z.getYear() == year){
                list.add(z);
            }
        }
        int countryPocet = list.size();
        sumZeme.setCountryCount(countryPocet);

        int count = 0;
        int pop = 0;
        double totalLifeExp = 0;
        double totalgdpPercap = 0;
        Zeme highestZeme = list.get(0);
        Zeme lowestZeme = list.get(0);

        for (Zeme z : list){
            count++;
            pop += z.getPop();
            totalLifeExp += z.getLifeExp();
            totalgdpPercap += z.getGdpPercap();
            if (highestZeme.getLifeExp() < z.getLifeExp()){
                highestZeme = z;
            }
            if (lowestZeme.getLifeExp() > z.getLifeExp()){
                lowestZeme = z;
            }
        }

        sumZeme.setTotalPopulation(pop);
        sumZeme.setAverageLifeExp(totalLifeExp/ (double) count);
        sumZeme.setAverageGdpPercap(totalgdpPercap/ (double) count);
        sumZeme.setHighestLifeExpCountry(highestZeme.getCountry());
        sumZeme.setLowestLifeExpCountry(lowestZeme.getCountry());

        return sumZeme;

    }

    @GetMapping("/improvment")
    public List<ZemeZlepseni>  improvment(@RequestParam int fromYear,  @RequestParam int toYear, @RequestParam int limit) {
        load();

        List<ZemeZlepseni> list = new ArrayList<>();
        for (Zeme z :  zeme){
            Zeme fromZ = new Zeme();
            Zeme toZ = new Zeme();
            if (fromZ.getCountry().equals(z.getCountry())){

            }
        }
        return list;

//        ZemeZlepseni zemeZlepseni = new ZemeZlepseni(fromZ.getCountry(), fromZ.getContinent(), fromYear, toYear, fromZ.getLifeExp(), toZ.getLifeExp(), toZ.getLifeExp() - fromZ.getLifeExp());
//        list.add(zemeZlepseni);
//        toZ = new Zeme();


    }

    public void load(){


        try {
            Scanner sc = new Scanner(new File("gapminderDataFiveYear.csv"));
            sc.nextLine();

            while (sc.hasNextLine()){
                String line = sc.nextLine();
                String[] pole = line.split(",");
                Zeme z = new  Zeme(pole[0], Integer.parseInt(pole[1]), Integer.parseInt(pole[2]), pole[3], Double.parseDouble(pole[4]), Double.parseDouble(pole[5]));
                zeme.add(z);
            }

        }catch (Exception e){
            System.out.println(e.getMessage() + " Error ");
        }

    }


}
