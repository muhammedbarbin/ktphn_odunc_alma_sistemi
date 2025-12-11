package lab_interface;

public class Roman extends Kitap {
	protected String tur;
	
	public Roman(String ad, String yazar,int stok) {
		super(ad,yazar,stok);
		this.tur="Roman";
	}

	@Override
	public void turYazdir() {
		// TODO Auto-generated method stub
		System.out.println("tur: "+tur);
	}

	@Override
	public void bilgileriYazdir() {
		// TODO Auto-generated method stub
		super.bilgileriYazdir();
	}

	@Override
	public void oduncAl(String mesaj) throws StokYetersizException {
		// TODO Auto-generated method stub
		if(stok<=0) {
			throw new StokYetersizException(mesaj);
		}
		stok--;
		System.out.println("Roman odunc verıldı ");
	}

	
	}

	

	


	
	


