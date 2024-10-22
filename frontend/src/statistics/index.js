import { Table } from "reactstrap";
import useFetchState from "../util/useFetchState";

export default function StatisticsList() {
    const [statistics, setStatistics] = useFetchState([], `/api/v1/statistics`);
    const imgnotfound = "https://cdn-icons-png.flaticon.com/512/48/48639.png";
    const statisticsList = statistics.map((s) => {
        return (
          <tr key={s.id}>
            <td className="text-center">{s.name}</td>
            <td className="text-center">{s.matchesPlayed}</td>
            <td className="text-center">{s.matchesWon}</td>
            <td className="text-center">{s.matchesLost}</td>
            
            <td className="text-center">
              <img
                src={s.properties.picUrl ? s.properties.picUrl : imgnotfound}
                alt={s.name}
                width="50px"
              />
            </td>
          </tr>
        );
      });
      return (
        <div>
          <div className="admin-page-container">
            <h1 className="text-center">Statistics</h1>
            <div>
              <Table aria-label="statistics" className="mt-4">
                
                <tbody>{statisticsList}</tbody>
              </Table>
            </div>
          </div>
        </div>
      );
    }

