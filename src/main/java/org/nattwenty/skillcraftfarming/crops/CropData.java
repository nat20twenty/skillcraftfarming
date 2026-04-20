package org.nattwenty.skillcraftfarming.crops;

import sereneseasons.api.season.Season;

import java.util.List;

public record CropData(int crop_lifetime, List<Season> fertile_seasons) {

    public int getLifetime() {
        return this.crop_lifetime;
    }

    public boolean isFertile(Season season) {
        return this.fertile_seasons.contains(season);
    }
}
