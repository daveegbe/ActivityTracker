/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package activitytracker;

/**
 *
 * @author Sharon Egbe
 */
public class ActivityTracker {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
     int dayOfWeek = 4 ;
 String activity;
 switch (dayOfWeek) {
 case 1:
 activity = "Running";
 break;
 case 2:
 activity = "Cycling";
 break;
 case 3:
 activity = "Yoga";
 break;
 case 4:
 activity = "Swimming";                                                                                      break;
 case 5:
 activity = "Walking";
 break;
 default:
 activity = "Rest";
 break;
        // TODO code application logic here
    }
 }
