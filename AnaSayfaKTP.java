package lab_interface;
import java.util.Scanner;
public class AnaSayfaKTP {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input=new Scanner(System.in);
		Kitap[] ktp= {new Roman("efuli","ahmet",9), new DersKitabı("kar tanesi","serkan",-1)};
		System.out.println("===KÜTÜPHANE SİSTEMİ===");
		ktp[0].bilgileriYazdir();
		ktp[1].bilgileriYazdir();
		System.out.println("hangi kitabı ödünç almak istersiniz?");
		System.out.println("1)Roman");
		System.out.println("2)Ders Kitabı");
		System.out.println("Seçim: ");
		int secim=input.nextInt();
			try {
				if(secim==1) {
				ktp[0].oduncAl("roman stok yetersiz");
				}
				if(secim==2) {
					ktp[1].oduncAl("ders kitabı stok stok yetersiz");
				}
				System.out.println("ödünç akma işlemi başarılı");

			}catch(StokYetersizException e){
			    System.out.println(e.getMessage());
			}
			finally {
				System.out.println("işlem basarılı");

			}

		}
		
		


		
	}


