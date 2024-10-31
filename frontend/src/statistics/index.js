import { useState } from "react";
import { Table } from "reactstrap";
import useFetchState from "../util/useFetchState";
import tokenService from "../services/token.service";
import getErrorModal from "../util/getErrorModal";

const jwt = tokenService.getLocalAccessToken();


export default function StatisticsList() {
    const [message, setMessage] = useState(null);
    const [visible, setVisible] = useState(false);
    const [statistics, setStatistics] = useFetchState(
      [], 
      `/api/v1/statistics`,
      jwt,
      setMessage,
      setVisible);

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

  const modal = getErrorModal(setVisible, visible, message);


      return (
        <div>
          <div className="admin-page-container">
            <h1 className="text-center">Statistics</h1>
            {modal}
            <div>
              <Table aria-label="statistics" className="mt-4">
                <tbody>{statisticsList}</tbody>
              </Table>
            </div>
          </div>
        </div>
      );
    }

