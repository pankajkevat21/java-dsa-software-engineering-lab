package demos;

public class ClockCalendarSimulation {
    public static void main(String[] args) throws InterruptedException {
      int minutes =0;
      int hour  =0;
      int count =1;
      int dayCounter =0;
      int monthCounter =1;
      int cDays =0;
      int dayCounterForMonth =0;
      int MonthTraverse =0;
      String days[] = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday"," Saturday" ,"Sunday"};
      String months[] = {"January", "February", "March", "April", "May", "June",
                        "July", "August", "September", "October", "November", "December"};
        for (int second = 0; second <=60 ; second++) {
           if(second==60){
               second =0;
               minutes++;
           }
           if(minutes==60){
               minutes =0;
               hour++;
           }
           if(hour==12)
           {
               cDays++;
               count++;
               if(count==2){
                   dayCounterForMonth++;

                   if(dayCounterForMonth==30)
                   {
                       MonthTraverse++;
                       System.out.println(months[MonthTraverse]);
                       if(MonthTraverse==12)
                       {
                           MonthTraverse =0;
                       }
                       dayCounterForMonth =0;

                   }
                   count =1;
                   dayCounter++;
                   if(dayCounter==7)
                   {
                       monthCounter++;
                       }
                       dayCounter=0;
                   }

               }
               hour =1;
           }

//            System.out.println(second);
        }
//        System.out.println();

    }
