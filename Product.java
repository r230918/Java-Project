public class Product {
    private String name;

    public Product(String name) {
        this.name = name;
    }
    public String getName() { return name; }

    @Override
    public String toString() {
        return name;
    }

    @Override
    public int hashCode() { return name.hashCode(); }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Product)) return false;
        Product p = (Product) o;
        return this.name.equals(p.name);
    }
}
