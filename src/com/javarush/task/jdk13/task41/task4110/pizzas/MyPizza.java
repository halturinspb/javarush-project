package com.javarush.task.jdk13.task41.task4110.pizzas;

public class MyPizza {
    private final PizzaType type;
    private final String dough;
    private final String sauce;
    private final String topping;

    public MyPizza(PizzaType type, String dough, String sauce, String topping) {
        this.type = type;
        this.dough = dough;
        this.sauce = sauce;
        this.topping = topping;
    }

    public static MyPizzaBuilder builder() {
        return new MyPizzaBuilder();
    }

    public PizzaType getType() {
        return type;
    }

    public String getDough() {
        return dough;
    }

    public String getSauce() {
        return sauce;
    }

    public String getTopping() {
        return topping;
    }

    public static class MyPizzaBuilder {
        private PizzaType type;
        private String dough;
        private String sauce;
        private String topping;

        MyPizzaBuilder() {
        }

        public MyPizzaBuilder type(PizzaType type) {
            this.type = type;
            return this;
        }

        public MyPizzaBuilder dough(String dough) {
            this.dough = dough;
            return this;
        }

        public MyPizzaBuilder sauce(String sauce) {
            this.sauce = sauce;
            return this;
        }

        public MyPizzaBuilder topping(String topping) {
            this.topping = topping;
            return this;
        }

        public MyPizza build() {
            return new MyPizza(this.type, this.dough, this.sauce, this.topping);
        }

        public String toString() {
            return "MyPizza.MyPizzaBuilder(type=" + this.type + ", dough=" + this.dough + ", sauce=" + this.sauce + ", topping=" + this.topping + ")";
        }
    }
}

