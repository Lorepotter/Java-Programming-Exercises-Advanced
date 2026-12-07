package it.unibs.ps.Factory;

public class ShoppingCart {
		private static final String msgPriceCart = "Il costo totale degli articoli nel carrello è: %.2f€.";
		private static final String msgProductsInTheCartAfterDiscounts = "Articoli nel carrello dopo aver effettuato lo sconto sui prezzi degli articoli: ";
		private static final String msgProdcutsInTheCart = "Prodotti all'interno del carrello: ";
		private static final double elettronicDiscountValue = 0.10;
		private static final double stationeryDiscountValue = 0.00;
	public static void main(String[] args) {
		double priceCart = 0.00;
		ElectronicProducts electronicProduct = new ElectronicProducts("Computer", 512.45);
		StationeryProducts stationeryProduct = new StationeryProducts("astuccio", 23.50);
		GenericsProducts genericProduct = new GenericsProducts("Fazzoletti", 5.00);
		Discount<GenericsProducts> discountGenericProduct = new Discount<GenericsProducts>() {
			public void priceWithDiscount(double discount, GenericsProducts product) {
				double priceDiscount = product.getPrice() * discount;
				product.setPrice(product.getPrice() - priceDiscount);
			}
		};
		System.out.println(msgProdcutsInTheCart);
		System.out.println(electronicProduct.toString());
		System.out.println(stationeryProduct.toString());
		System.out.println(genericProduct.toString());
		priceCart = electronicProduct.getPrice() + stationeryProduct.getPrice() + genericProduct.getPrice();
		System.out.println(String.format(msgPriceCart, priceCart));
		electronicProduct.priceWithDiscount(elettronicDiscountValue, electronicProduct);
		stationeryProduct.priceWithDiscount(stationeryDiscountValue, stationeryProduct);
		discountGenericProduct.priceWithDiscount(0.20, genericProduct);
		System.out.println(msgProductsInTheCartAfterDiscounts);
		System.out.println(electronicProduct.toString());
		System.out.println(stationeryProduct.toString());
		System.out.println(genericProduct.toString());
		priceCart = electronicProduct.getPrice() + stationeryProduct.getPrice() + genericProduct.getPrice();
		System.out.println(String.format(msgPriceCart, priceCart));
	}
}
