
public class XuLy {

	public XuLy() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		int n =1;
		int tong=0;
		while(tong<=10000) {
			tong+=n;
			n++;
		}
		System.out.println("Số nguyên dương nhỏ nhất thỏa điều kiện là: " + (n - 1));

	}

}
