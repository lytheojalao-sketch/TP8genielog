package champollion;

public class ServicePrevu {
	private int volumeCM;
    private int volumeTD;
    private int volumeTP;
    private final UE ue;

    public ServicePrevu(int volumeCM, int volumeTD, int volumeTP, UE ue) {
        this.volumeCM = volumeCM;
        this.volumeTD = volumeTD;
        this.volumeTP = volumeTP;
        this.ue = ue;
    }

    public int getVolumeCM() { 
		return volumeCM; 
	}
    public void setVolumeCM(int v) { 
		this.volumeCM = v; 
	}
    public int getVolumeTD() { 
		return volumeTD; 
	}
    public void setVolumeTD(int v) { 
		this.volumeTD = v; 
	}
    public int getVolumeTP() { 
		return volumeTP;
	}
    public void setVolumeTP(int v) { 
		this.volumeTP = v; 
	}
    public UE getUe() { 
		return ue; 
	}
	
}
