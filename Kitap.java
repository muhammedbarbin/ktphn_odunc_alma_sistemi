package lab_interface;

public abstract class Kitap implements oduncalabilir {
	protected String ad;
	protected String yazar;
	protected int stok;
	
	public Kitap(String ad, String yazar,int stok) {
		this.ad=ad;
		this.yazar=yazar;
		this.stok=stok;
	}
	
	public abstract void  turYazdir();
	
	public void bilgileriYazdir() {
		System.out.println("kitap: "+ad);
		System.out.println("yazar: "+yazar );
		System.out.println("stok: "+stok);
	}

	@Override
	public void oduncAl(String mesaj) throws StokYetersizException {
		// TODO Auto-generated method stub
		
	}

	

	
	
		
	
	
}
