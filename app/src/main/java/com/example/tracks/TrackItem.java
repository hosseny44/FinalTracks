package com.example.tracks;

import android.os.Parcel;
import android.os.Parcelable;

public class TrackItem implements Parcelable {
    private String id;

    private String trackName;
    private String raceDistance;
    private String numberOfLaps;
    private String firstGrandPrix;
    private String imageUrl;

    // details fragment
    private String circuitType;
    private String trackDirection;
    private String trackWidth;
    private String tyreWear;
    private String weatherConditions;
    private String elevation;
    private String drivingDifficulty;
    private String phone;




    public TrackItem() { }

    public TrackItem( String id,String trackName, String raceDistance, String numberOfLaps, String firstGrandPrix,
                     String imageUrl ,  String circuitType, String trackDirection,
                     String trackWidth, String tyreWear, String weatherConditions, String elevation,
                     String drivingDifficulty , String phone) {
        this.id=id;
        this.trackName = trackName;
        this.raceDistance = raceDistance;
        this.numberOfLaps = numberOfLaps;
        this.firstGrandPrix = firstGrandPrix;
        this.imageUrl = imageUrl;
        this.circuitType = circuitType;
        this.trackDirection = trackDirection;
        this.trackWidth = trackWidth;
        this.tyreWear = tyreWear;
        this.weatherConditions = weatherConditions;
        this.elevation = elevation;
        this.drivingDifficulty = drivingDifficulty;
        this.phone = phone;
    }

    protected TrackItem(Parcel in) {
        this.id = in.readString();
        trackName = in.readString();
        raceDistance = in.readString();
        numberOfLaps = in.readString();
        firstGrandPrix = in.readString();
        imageUrl = in.readString();
        circuitType = in.readString();
        trackDirection = in.readString();
        trackWidth = in.readString();
        tyreWear = in.readString();
        weatherConditions = in.readString();
        elevation = in.readString();
        drivingDifficulty = in.readString();
        phone = in.readString();
    }

    public static final Creator<TrackItem> CREATOR = new Creator<TrackItem>() {
        @Override
        public TrackItem createFromParcel(Parcel in) {
            return new TrackItem(in);
        }

        @Override
        public TrackItem[] newArray(int size) {
            return new TrackItem[size];
        }
    };
    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.id);
        dest.writeString(trackName);
        dest.writeString(raceDistance);
        dest.writeString(numberOfLaps);
        dest.writeString(firstGrandPrix);
        dest.writeString(imageUrl);
        dest.writeString(circuitType);
        dest.writeString(trackDirection);
        dest.writeString(trackWidth);
        dest.writeString(tyreWear);
        dest.writeString(weatherConditions);
        dest.writeString(elevation);
        dest.writeString(drivingDifficulty);
        dest.writeString(phone);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
    public String getTrackName() { return trackName; }
    public void setTrackName(String trackName) { this.trackName = trackName; }

    public String getRaceDistance() { return raceDistance; }
    public void setRaceDistance(String raceDistance) { this.raceDistance = raceDistance; }

    public String getNumberOfLaps() { return numberOfLaps; }
    public void setNumberOfLaps(String numberOfLaps) { this.numberOfLaps = numberOfLaps; }

    public String getFirstGrandPrix() { return firstGrandPrix; }
    public void setFirstGrandPrix(String firstGrandPrix) { this.firstGrandPrix = firstGrandPrix; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public String getCircuitType() { return circuitType; }
    public void setCircuitType(String circuitType) { this.circuitType = circuitType; }

    public String getTrackDirection() { return trackDirection; }
    public void setTrackDirection(String trackDirection) { this.trackDirection = trackDirection; }

    public String getTrackWidth() { return trackWidth; }
    public void setTrackWidth(String trackWidth) { this.trackWidth = trackWidth; }

    public String getTyreWear() { return tyreWear; }
    public void setTyreWear(String tyreWear) { this.tyreWear = tyreWear; }

    public String getWeatherConditions() { return weatherConditions; }
    public void setWeatherConditions(String weatherConditions) { this.weatherConditions = weatherConditions; }

    public String getElevation() { return elevation; }
    public void setElevation(String elevation) { this.elevation = elevation; }

    public String getDrivingDifficulty() { return drivingDifficulty; }
    public void setDrivingDifficulty(String drivingDifficulty) { this.drivingDifficulty = drivingDifficulty; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }



    @Override
    public int describeContents() {
        return 0;
    }

    // toString method
    @Override
    public String toString() {
        return "TrackItem{" +
                "trackName:='" + trackName + '\'' +
                ", raceDistance='" + raceDistance + '\'' +
                ", numberOfLaps='" + numberOfLaps + '\'' +
                ", firstGrandPrix='" + firstGrandPrix + '\'' +
                ", imageUrl='" + imageUrl + '\'' +
                ", circuitType='" + circuitType + '\'' +
                ", trackDirection='" + trackDirection + '\'' +
                ", trackWidth='" + trackWidth + '\'' +
                ", tyreWear='" + tyreWear + '\'' +
                ", weatherConditions='" + weatherConditions + '\'' +
                ", elevation='" + elevation + '\'' +
                ", drivingDifficulty='" + drivingDifficulty + '\'' +
                ", phone='" + phone + '\'' +
                '}';
    }
}
