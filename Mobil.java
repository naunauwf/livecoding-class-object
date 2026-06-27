public class Mobil {

  boolean nyalakan;
  int kecepatan;

  public Mobil()  {
    this.nyalakan = false;
    this.kecepatan = 0;
  }

  void nyalakan () {
    this.nyalakan = true;
    this.kecepatan = 0;
    System.out.println("Mesin Nyala, kecepatan " + this.kecepatan);
  }

  void matikan() {
    this.nyalakan = false;
    this.kecepatan = 0;
    System.out.println("Mesin Mati, kecepatan " + this.kecepatan);
  }

  void gas() {
    if(this.nyalakan) {
      this.kecepatan += 5;
      System.out.println("Gas, Kecepatan: " + this.kecepatan);
    } else {
      System.out.println("Mesin Mati Tidak Bisa Gas");
    }
  }

  void rem() {
    if(this.nyalakan) {
      this.kecepatan -= 5;
      System.out.println("Rem, Kecepatan: " + this.kecepatan);
    } else {
      System.out.println("Mesin Mati Tidak Bisa Rem");
    }
  }
}