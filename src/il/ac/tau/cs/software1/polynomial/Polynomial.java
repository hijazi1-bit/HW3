package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	private double[]poly;
	 

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		
		poly = new double[]{0};
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		poly = coefficients.clone();
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		if(poly.length == 0){
			return 0;
		}
		for (int i=poly.length-1;i>=0;i--){
			if(poly[i]!=0){
				return i;
			}
		}
		return 0;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		if(n>=poly.length){
			return 0.0;
		}
		return poly[n];
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if (n >= poly.length && c == 0) {
    		return;
		}
		if(n>=poly.length){
			
			double []array=new double[n+1];
			for (int i=0;i<poly.length;i++){
					array[i]=poly[i];
				
			}
			array[n]=c;
			poly=array;
		}
		else{
			poly[n]=c;
		}
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		Polynomial c;
		int len=0;
		
		if(polynomial.getDegree()>this.getDegree()){
			len = polynomial.getDegree();
		}
		else{
			len = this.getDegree();
		}
		double [] arr = new double[len+1];
		for(int i=0;i<len+1;i++){
			arr[i]=this.getCoefficient(i)+polynomial.getCoefficient(i);
		}
		c= new Polynomial(arr);
		return c;
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		Polynomial c ;
		double [] arr = new double[this.getDegree()+1];
		for (int i = 0;i<arr.length;i++){
			arr[i]=this.getCoefficient(i);
			arr[i]*=a;
		}
		c= new Polynomial(arr);
		return c;
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double sum = 0.0;

    	for (int i = this.getDegree(); i >= 0; i--) {
        	sum = sum * x + this.getCoefficient(i);
    	}

    	return sum;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		Polynomial c;
		int x = this.getDegree();
		double[]arr = new double[Math.max(1,x)];
		for(int i=1;i<x+1;i++){
			arr[i-1]=this.getCoefficient(i)*i;
		}
		c= new Polynomial(arr);
		return c;
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial first;
		Polynomial sec;
		first = this.getFirstDerivation();
		sec= first.getFirstDerivation();
		if(first.computePolynomial(x)==0 && sec.computePolynomial(x)!=0){
			return true;
		}
		return false;
	}
}
