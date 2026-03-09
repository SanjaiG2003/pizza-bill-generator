public class Pizza{

        private int price;
        private boolean veg;
        private int extracheeseprice = 100;
        private int extratoppingsprice = 150;
        private int backpackprice = 20;
        private int basePizzaPrice ;
        private boolean isExtraCheeseAdded = false;
        private boolean isExtraToppingsAdded = false;
        private boolean isTakeAwayadded = false;

        public Pizza(boolean veg){
            this.veg = veg;
            if(this.veg){
                this.price = 300;
            }
            else{
                this.price = 400;
            }
        }

        public void addExtraChesse(){
            System.out.println("Extra Cheese added");
            this.price += extracheeseprice;
            isExtraCheeseAdded = true;
        }

        public void addExtraToppings(){
            System.out.println("Extra toppings added");
            this.price += extratoppingsprice;
            isExtraToppingsAdded =true;

        }

        public void TakeAway(){
            System.out.println("Take away opted");
            this.price += backpackprice;
            isTakeAwayadded = true;
        }

        public void GetBill(){
            String bill = "";
            System.out.println("Pizza" + basePizzaPrice);
            if(isExtraCheeseAdded){
                bill += "Extra Cheese added : " + extracheeseprice + "\n";
            }

            if(isExtraToppingsAdded){
                bill += "Extra toppings added : " + extratoppingsprice + "\n";
            }

            if(isTakeAwayadded){
                bill += "Extra Cheese added : " + backpackprice + "\n";
            }

            bill += "Bill :" +this.price + "\n";
            System.out.println(bill);
        }
    }
