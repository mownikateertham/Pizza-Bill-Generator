

public class Pizza{
    private int price;
    private Boolean veg;
    private int extraCheesePrice=100;
    private int extraToppingsPrice=150;
    private int backPack=20;
    private int basePizzaPrice;
    private Boolean isExtraCheeseAdded=false;
    private Boolean isExtraToppingsAdded=false;
    private Boolean isOptedForTakeAway=false;
    public Pizza(Boolean veg){
        this.veg=veg;
        if(this.veg){
            this.price=300;

        }else{
            this.price=400;
        }
        basePizzaPrice=this.price;
    }
    public void addExtraCheese(){
        isExtraCheeseAdded=true;
        System.out.println("Extra cheese");
        this.price+=extraCheesePrice;
    }
    public void addExtraToppings(){
        isExtraToppingsAdded=true;

System.out.println("Extra topping");
 this.price+=extraToppingsPrice;
    }
    public void takeAway(){
        isOptedForTakeAway=true;
System.out.println("Take away");
this.price+=backPack;
    }
    public void getBill(){
     String bill="";
System.out.println("price:"+basePizzaPrice);
if(isExtraCheeseAdded){
    bill +="Extra cheese added:"+extraCheesePrice+"\n";
}
if(isExtraToppingsAdded){
    bill +="Extra Topping added:"+extraToppingsPrice+"\n";
}
if(isOptedForTakeAway){
    bill +="Take away"+backPack+"\n";
}
bill +="Bill:"+this.price+"\n";
System.out.println(bill);
    }
}
/*pizza :300
topping:100
cheese:100
take away:20 */