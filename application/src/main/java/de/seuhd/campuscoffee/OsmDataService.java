// OsmDataService.java
import com.vms.campuscoffee.domain.Pos;
public interface OsmDataService {
    /**
     * Fetches a POS entity from OpenStreetMap using the provided OSM ID.
     *
     * @param osmId The unique identifier for the POS in OpenStreetMap.
     * @return A Pos entity containing the data retrieved from OpenStreetMap.  Returns null if no data is found or an error occurs.
     * @throws IllegalArgumentException if the osmId is null or empty.
     */
    Pos fetchPosData(String osmId);
}