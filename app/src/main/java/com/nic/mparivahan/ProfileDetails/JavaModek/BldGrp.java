package com.nic.mparivahan.ProfileDetails.JavaModek;

import androidx.annotation.NonNull;

public class BldGrp
{
    public String bldgrpName;

    public void setBldgrpName(String bldgrpName)
    {
        this.bldgrpName = bldgrpName.trim().replace("\\s","");
    }


    public String getBldgrpName() {
        return bldgrpName;
    }

    @NonNull
    @Override
    public String toString() {
        return  this.bldgrpName.trim().replace("\\s","").toString();
    }

}
