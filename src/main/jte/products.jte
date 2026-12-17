@import java.util.List
@import io.sol.cakelightmanagementsystem.catalogue.domain.CakeSpecification
@import io.sol.cakelightmanagementsystem.catalogue.domain.ResaleItem

@param List<CakeSpecification> cakeSpecifications
@param List<ResaleItem> resaleItems

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Cakelight Bakery - Products & Catalogue</title>
    <style>
        body { font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, sans-serif; margin: 2rem; background: #fafafa; color: #333; }
        h1, h2 { color: #8b3a0f; }
        .grid { display: grid; grid-template-columns: 1fr 1fr; gap: 2rem; }
        .card { background: white; border-radius: 8px; padding: 1.5rem; box-shadow: 0 2px 4px rgba(0,0,0,0.08); }
        table { width: 100%; border-collapse: collapse; margin-top: 1rem; }
        th, td { text-align: left; padding: 0.75rem; border-bottom: 1px solid #eee; }
        th { background: #fdf2e9; color: #8b3a0f; }
        .badge { display: inline-block; padding: 0.25rem 0.5rem; border-radius: 4px; font-size: 0.8rem; background: #e2e8f0; margin-right: 0.25rem; }
        .price { font-weight: bold; color: #2e7d32; }
    </style>
</head>
<body>
    <h1>Cakelight Bakery - Products Catalogue</h1>
    <p>Kyengera Main Outlet Management System</p>

    <div class="grid">
        <div class="card">
            <h2>Baked Cake Specifications</h2>
            @if(cakeSpecifications.isEmpty())
                <p>No cake specifications recorded yet.</p>
            @else
                <table>
                    <thead>
                        <tr>
                            <th>Name</th>
                            <th>Shape & Size</th>
                            <th>Flavor</th>
                            <th>Base Price</th>
                            <th>Icings</th>
                        </tr>
                    </thead>
                    <tbody>
                        @for(var spec : cakeSpecifications)
                            <tr>
                                <td>${spec.getName()}</td>
                                <td>${spec.getShape().name()} (${spec.getDimension()})</td>
                                <td>${spec.getBaseFlavor()}</td>
                                <td class="price">UGX ${spec.getBasePriceUgx()}</td>
                                <td>
                                    @for(var icing : spec.getSupportedIcingTypes())
                                        <span class="badge">${icing.name()}</span>
                                    @endfor
                                </td>
                            </tr>
                        @endfor
                    </tbody>
                </table>
            @endif
        </div>

        <div class="card">
            <h2>Retail Resale Items (Candles, Poppers, etc.)</h2>
            @if(resaleItems.isEmpty())
                <p>No retail resale items recorded yet.</p>
            @else
                <table>
                    <thead>
                        <tr>
                            <th>Item Name</th>
                            <th>SKU</th>
                            <th>Selling Price</th>
                            <th>Stock Units</th>
                        </tr>
                    </thead>
                    <tbody>
                        @for(var item : resaleItems)
                            <tr>
                                <td>${item.getName()}</td>
                                <td>${item.getSku() != null ? item.getSku() : "-"}</td>
                                <td class="price">UGX ${item.getSellingPriceUgx()}</td>
                                <td>${item.getStockQuantity()} units</td>
                            </tr>
                        @endfor
                    </tbody>
                </table>
            @endif
        </div>
    </div>
</body>
</html>
