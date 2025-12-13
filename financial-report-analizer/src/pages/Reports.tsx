import { useState } from 'react'

function Reports() {
  const [code, setCode] = useState<string>('');
  const [companyData, setCompanyData] = useState<any[]>([]);

  const fetchCompanyData = async (e? : React.FormEvent<HTMLFormElement>) => {
    e?.preventDefault();

    try {
      const response = await fetch('http://localhost:8081/report/' + code, {
        method: 'GET',
      });

      if (response.ok) {
        const data = await response.json();
        setCompanyData(data);
      } else {
        console.error('Failed to fetch company data:', response.statusText);
      }
    } catch (error) {
      console.error('Error fetching company data:', error);
    }
  }

  const formatRupees = (value: number | string) => {
    return new Intl.NumberFormat('en-IN', {
      style: 'currency',
      currency: 'LKR',
      maximumFractionDigits: 2,
      }).format(Number(value));
  };

  const handleMarketPriceChange = async (code: string, marketPrice: number) => { 
    const requestBody = {
      marketPrice: marketPrice
    }

    try {
      const response = await fetch('http://localhost:8081/report/update/market-price/' + code , {
        method: 'PUT',
        headers: {
          'Content-Type': 'application/json',
        },
        body: JSON.stringify(requestBody),
      });

      if (response.ok) {
        fetchCompanyData();
      } else {
        console.error('Failed to update market price:', response.statusText);
      }
    } catch (error) {
      console.error('Error updating market price:', error);
    }
  }

  return (
    <>
     {/* Search Form */}
     <div className="flex p-4 " style={{marginLeft: "250px", width: "500px"}}>
        <form className="mb-4 d-flex gap-2" onSubmit={fetchCompanyData}>
        <input
          type="text"
          className="form-control"
          placeholder="Search by company name or code"
          onChange={(e) => setCode(e.target.value)}
        />
        <button type="submit" className="btn btn-primary">
          Search
        </button>
      </form>
     </div>
      

      <div className="flex-grow-1 p-4 " style={{marginLeft: "250px"}}>
        <h1>Company Financial Details</h1>
        {companyData.length !== 0 && (
          <table className="mb-3">
            <tbody>
              <tr>
                <th>Company Name : </th>
                <td>{companyData[0]?.companyName}</td>
              </tr>
              <tr>
                <th>Company Code : </th>
                <td>{companyData[0]?.code}</td>
              </tr>
            </tbody>
          </table>
        )}
      
        {/* Table */}
        <div className="table-responsive">
          <table className="table table-bordered table-hover table-striped align-middle">
            <thead className="table-dark">
              <tr>
                <th>Years</th>
                <th>Revenue</th>
                <th>Cost of Sales</th>
                <th>Gross Profit</th>
                <th>Operating Profit</th>
                <th>Net Profit</th>
                <th>Total Assets</th>
                <th>Total Equity</th>
                <th>Total Liability</th>
                <th>EPS</th>
                <th>DPS</th>
                <th>Market Price</th>
                <th>Gross Profit Margin (%)</th>
                <th>Net Profit Margin (%)</th>
                <th>Return on Assets (%)</th>
                <th>Return on Equity (%)</th>
                <th>Price to Book Value</th>
                <th>BVPS</th>
                <th>NAV</th>
                <th>Dividend Yield (%)</th>
              </tr>
            </thead>
            <tbody>
              {companyData.map((company, index) => (
                <tr key={index}>
                  <td>{company.year}</td>
                  <td 
                    style={{ color: company.revenue <= 0? 'red' : '' }}>
                      {formatRupees(company.revenue)}
                  </td>
                  <td 
                    style={{ color: company.cos <= 0? 'red' : '' }}>
                      {formatRupees(company.cos)}
                  </td>
                  <td 
                    style={{ color: company.grossProfit <= 0? 'red' : '' }}>
                      {formatRupees(company.grossProfit)}
                  </td>
                  <td 
                    style={{ color: company.operatingProfit <= 0? 'red' : '' }}>
                      {formatRupees(company.operatingProfit)}
                  </td>
                  <td 
                    style={{ color: company.netProfit <= 0? 'red' : '' }}>
                      {formatRupees(company.netProfit)}
                  </td>
                  <td 
                    style={{ color: company.totalAssets <= 0? 'red' : '' }}>
                      {formatRupees(company.totalAssets)}
                  </td>
                  <td 
                    style={{ color: company.totalEquity <= 0? 'red' : '' }}>
                      {formatRupees(company.totalEquity)}
                  </td>
                  <td 
                    style={{ color: company.totalLiability <= 0? 'red' : '' }}>
                      {formatRupees(company.totalLiability)}
                  </td>
                  <td 
                    style={{ color: company.eps <= 0? 'red' : '' }}>
                      {formatRupees(company.eps)}
                  </td>
                  <td 
                    style={{ color: company.dps <= 0? 'red' : '' }}>
                      {formatRupees(company.dps)}
                  </td>
                  <td>
                    <input
                      type="text"
                      value={company.marketPrice ?? ""}
                      onChange={(e) => {
                        const value = e.target.value;
                        setCompanyData(prev =>
                          prev.map(c =>
                            c.code === company.code ? { ...c, marketPrice: value } : c
                          )
                        );
                      }}
                      onBlur={(e) => {
                        const text = e.target.value.trim();
                        if (text === "") return;
                        const numericValue = Number(text);

                        if (!isNaN(numericValue)) {
                          handleMarketPriceChange(company.code, numericValue);
                        }
                      }}
                    />

                  </td>
                  <td 
                    style={{ color: company.grossProfitMargin <= 0? 'red' : '' }}>
                      {company.grossProfitMargin}
                  </td>
                  <td 
                    style={{ color: company.netProfitMargin <= 0? 'red' : '' }}>
                      {company.netProfitMargin}
                  </td>
                  <td 
                    style={{ color: company.cos <= 0? 'red' : '' }}>
                      {company.returnOnAssets}
                  </td>
                  <td 
                    style={{ color: company.cos <= 0? 'red' : '' }}>
                      {company.returnOnEquity}
                  </td>
                  <td 
                    style={{ color: company.cos <= 0? 'red' : '' }}>
                      {company.priceToBook}
                  </td>
                  <td 
                    style={{ color: company.bvps >= company.marketPrice ? 'green' : 'red', fontWeight: 'bold' }}>
                    <i className={company.bvps >= company.marketPrice ? "bi bi-caret-up-fill" : "bi bi-caret-down-fill"}></i>{company.bvps}
                  </td>
                  <td 
                    style={{ color: company.nav >= company.marketPrice ? 'green' : 'red', fontWeight: 'bold' }}>
                      <i className={company.nav >= company.marketPrice ? "bi bi-caret-up-fill" : "bi bi-caret-down-fill"}></i> {company.nav}
                  </td>
                  <td>{company.dividendYield}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </div>
    </>
  )
}

export default Reports
