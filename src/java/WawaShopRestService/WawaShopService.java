package WawaShopRestService;

import SMLWebService.Routine;
import java.io.ByteArrayInputStream;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.security.MessageDigest;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import javax.ws.rs.Consumes;
import javax.ws.rs.DefaultValue;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.QueryParam;
import javax.ws.rs.core.CacheControl;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.EntityTag;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Request;
import javax.ws.rs.core.Response;
import org.apache.tomcat.util.codec.binary.Base64;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import utils._global;
import utils._routine;
import utils.myglobal;

@Path("wawashopservice")
public class WawaShopService {

    private static final int DEFAULT_PAGE = 1;
    private static final int DEFAULT_PAGE_SIZE = 20;
    private static final int MAX_PAGE_SIZE = 200;
    private static final int MAX_AGE_SECONDS = 604800;

    private String likeParam(String q) {
        return "%" + q.trim() + "%";
    }

    private int safePage(Integer page) {
        if (page == null || page < 1) {
            return DEFAULT_PAGE;
        }
        return page;
    }

    private int safePageSize(Integer pageSize) {
        if (pageSize == null || pageSize < 1) {
            return DEFAULT_PAGE_SIZE;
        }
        return Math.min(pageSize, MAX_PAGE_SIZE);
    }

    private String _formatDate(Date date) {
        SimpleDateFormat _format = new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH);
        return _format.format(date);
    }

    private static boolean isNotNull(String txt) {
        return txt != null && txt.trim().length() > 0 ? true : false;
    }

    @POST
    @Path("/additemtocart")
    public Response addItemToCart(
            String data
    ) throws Exception {
        String strProvider = "DATA";
        String strDatabaseName = "wawa2";
        JSONObject __objResponse = new JSONObject();

        __objResponse.put("success", false);
        try {
            String _guid_code = "";
            String _item_code = "";
            String _item_name = "";
            String _unit_code = "";
            String _barcode = "";
            String _qty = "";
            String _price = "";
            String _wh_code = "";
            String _shelf_code = "";
            String __cust_code = "";
            String __creator_code = "";
            String _stand_value = "";
            String _divide_value = "";
            String _ratio = "";
            String _item_type = "";
            if (data != null) {

                JSONArray objJSArr = new JSONArray(data);

                StringBuilder __query_builder = new StringBuilder();
                UUID uuid = UUID.randomUUID();
                String strGUID = uuid.toString();

                StringBuilder __deleteQuery = new StringBuilder();

                _routine __routine = new _routine();
                Connection __conn = __routine._connect(strDatabaseName.toLowerCase(), _global.FILE_CONFIG(strProvider));

                for (int i = 0; i < objJSArr.length(); i++) {
                    JSONObject objJSData = objJSArr.getJSONObject(i);
                    __cust_code = objJSData.has("cust_code") ? objJSData.getString("cust_code") : "";
                    __creator_code = objJSData.has("emp_code") ? objJSData.getString("emp_code") : "";
                    _guid_code = objJSData.has("guid_code") ? objJSData.getString("guid_code") : "";
                    _item_code = objJSData.has("item_code") ? objJSData.getString("item_code") : "";
                    _item_name = objJSData.has("item_name") ? objJSData.getString("item_name") : "";
                    _unit_code = objJSData.has("unit_code") ? objJSData.getString("unit_code") : "";
                    _barcode = objJSData.has("barcode") ? objJSData.getString("barcode") : "";
                    _qty = objJSData.has("qty") ? objJSData.get("qty").toString() : "1";
                    _price = objJSData.has("price") ? objJSData.get("price").toString() : "0";
                    _item_type = objJSData.has("item_type") ? objJSData.get("item_type").toString() : "0";
                    _wh_code = objJSData.has("wh_code") ? objJSData.getString("wh_code") : "";
                    _shelf_code = objJSData.has("shelf_code") ? objJSData.getString("shelf_code") : "";

                    _stand_value = objJSData.has("stand_value") ? objJSData.get("stand_value").toString() : "1";
                    _divide_value = objJSData.has("divide_value") ? objJSData.get("divide_value").toString() : "1";
                    _ratio = objJSData.has("ratio") ? objJSData.get("ratio").toString() : "1";

                    __deleteQuery.append("delete from ws_cart_order_temp where item_code = '" + _item_code + "' and unit_code = '" + _unit_code + "' and barcode = '" + _barcode + "' and cust_code = '" + __cust_code + "'  ;");

                    __query_builder.append("insert into ws_cart_order_temp (item_type,cust_code,guid_code,item_code,item_name,unit_code,barcode,qty,price,wh_code,shelf_code,creator_code,create_datetime,stand_value,divide_value,ratio) values ('" + _item_type + "','" + __cust_code + "','" + _guid_code + "','" + _item_code + "','" + _item_name + "','" + _unit_code + "','" + _barcode + "'"
                            + ",'" + _qty + "','" + _price + "','" + _wh_code + "','" + _shelf_code + "','" + __creator_code + "','now()','" + _stand_value + "','" + _divide_value + "','" + _ratio + "');");

                }
                Statement __stmt2;
                System.out.println("__query_builder" + __query_builder);
                Statement __stmtdelete = __conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
                __stmtdelete.executeUpdate(__deleteQuery.toString());
                __stmtdelete.close();

                __stmt2 = __conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
                __stmt2.executeUpdate(__query_builder.toString());
                __objResponse.put("msg", "success");
                __objResponse.put("success", true);
                __stmt2.close();
                __conn.close();

            } else {
                return Response.status(400).entity("{ERROR: Data is null}").build();
            }

        } catch (JSONException ex) {
            return Response.status(400).entity("{ERROR: " + ex.getMessage() + "}").build();
        }
        return Response.ok(__objResponse.toString(), MediaType.APPLICATION_JSON).build();
    }

    @GET
    @Path("/getcartitemlist")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getCartItemList(
            @QueryParam("cust_code") String custCode,
            @QueryParam("page") @DefaultValue("1") int page,
            @QueryParam("page_size") @DefaultValue("20") int pageSize,
            @QueryParam("search") String search
    ) {

        JSONObject res = new JSONObject();
        res.put("success", false);

        if (custCode == null || custCode.trim().isEmpty()) {
            return Response.status(400)
                    .entity("{\"error\":\"cust_code is required\"}")
                    .build();
        }

        int offset = (page - 1) * pageSize;

        Connection conn = null;
        PreparedStatement ps = null;
        PreparedStatement psCount = null;
        ResultSet rs = null;

        try {
            conn = new _routine()._connect(
                    "wawa2",
                    _global.FILE_CONFIG("DATA")
            );

            /* ================= SEARCH CONDITION ================= */
            String searchCondition = "";
            if (search != null && !search.trim().isEmpty()) {
                searchCondition
                        = " AND (item_code ILIKE ? OR item_name ILIKE ?) ";
            }

            /* ================= TOTAL COUNT ================= */
            String countSql
                    = "SELECT COUNT(*) AS total_count "
                    + "FROM ws_cart_order_temp "
                    + "WHERE cust_code = ? "
                    + searchCondition;

            psCount = conn.prepareStatement(countSql);
            int idx = 1;
            psCount.setString(idx++, custCode);

            if (!searchCondition.isEmpty()) {
                String kw = "%" + search.trim() + "%";
                psCount.setString(idx++, kw);
                psCount.setString(idx++, kw);
            }

            ResultSet rsCount = psCount.executeQuery();
            int totalCount = 0;
            if (rsCount.next()) {
                totalCount = rsCount.getInt("total_count");
            }
            rsCount.close();

            /* ================= DATA QUERY ================= */
            String sql
                    = "SELECT "
                    + "    cust_code, guid_code, item_code, item_name, unit_code, "
                    + "    item_type, barcode, qty, price, wh_code, shelf_code, "
                    + "    creator_code, create_datetime, stand_value, divide_value, "
                    + "    ratio, 0 AS balance_qty "
                    + "FROM ws_cart_order_temp "
                    + "WHERE cust_code = ? "
                    + searchCondition
                    + "ORDER BY item_code "
                    + "LIMIT ? OFFSET ?";

            ps = conn.prepareStatement(sql);
            idx = 1;
            ps.setString(idx++, custCode);

            if (!searchCondition.isEmpty()) {
                String kw = "%" + search.trim() + "%";
                ps.setString(idx++, kw);
                ps.setString(idx++, kw);
            }

            ps.setInt(idx++, pageSize);
            ps.setInt(idx++, offset);

            rs = ps.executeQuery();

            JSONArray items = new JSONArray();
            while (rs.next()) {
                JSONObject o = new JSONObject();
                o.put("cust_code", rs.getString("cust_code"));
                o.put("guid_code", rs.getString("guid_code"));
                o.put("item_code", rs.getString("item_code"));
                o.put("item_name", rs.getString("item_name"));
                o.put("unit_code", rs.getString("unit_code"));
                o.put("item_type", rs.getString("item_type"));
                o.put("barcode", rs.getString("barcode"));
                o.put("qty", rs.getBigDecimal("qty"));
                o.put("price", rs.getBigDecimal("price"));
                o.put("wh_code", rs.getString("wh_code"));
                o.put("shelf_code", rs.getString("shelf_code"));
                o.put("creator_code", rs.getString("creator_code"));
                o.put("create_datetime", rs.getString("create_datetime"));
                o.put("stand_value", rs.getBigDecimal("stand_value"));
                o.put("divide_value", rs.getBigDecimal("divide_value"));
                o.put("ratio", rs.getBigDecimal("ratio"));
                o.put("balance_qty", 0); // fix ไว้ 0
                items.put(o);
            }

            res.put("success", true);
            res.put("page", page);
            res.put("page_size", pageSize);
            res.put("total_count", totalCount);
            res.put("data", items);

        } catch (Exception e) {
            return Response.status(500)
                    .entity("{\"error\":\"" + e.getMessage() + "\"}")
                    .build();
        } finally {
            try {
                if (rs != null) {
                    rs.close();
                }
            } catch (Exception e) {
            }
            try {
                if (ps != null) {
                    ps.close();
                }
            } catch (Exception e) {
            }
            try {
                if (psCount != null) {
                    psCount.close();
                }
            } catch (Exception e) {
            }
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (Exception e) {
            }
        }

        return Response.ok(res.toString(), MediaType.APPLICATION_JSON).build();
    }

    @GET
    @Path("/getCartSummary")
    public Response getCartSummary(
            @QueryParam("cust_code") String custCode) {

        JSONObject res = new JSONObject();
        res.put("success", false);

        if (custCode == null || custCode.trim().isEmpty()) {
            return Response.status(400)
                    .entity("{\"error\":\"cust_code is required\"}")
                    .build();
        }

        try {
            Connection conn = new _routine()._connect(
                    "wawa2",
                    _global.FILE_CONFIG("DATA")
            );

            String sql
                    = "SELECT "
                    + "   COALESCE(SUM(qty * price), 0) AS total_price, "
                    + "   COALESCE(SUM(qty), 0)         AS total_qty, "
                    + "   COUNT(*)                      AS total_items "
                    + "FROM ws_cart_order_temp "
                    + "WHERE cust_code = ?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, custCode);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                res.put("total_price", rs.getBigDecimal("total_price"));
                res.put("total_qty", rs.getBigDecimal("total_qty"));
                res.put("total_items", rs.getInt("total_items"));
            } else {
                res.put("total_price", 0);
                res.put("total_qty", 0);
                res.put("total_items", 0);
            }

            rs.close();
            ps.close();
            conn.close();

            res.put("success", true);

        } catch (Exception e) {
            return Response.status(500)
                    .entity("{\"error\":\"" + e.getMessage() + "\"}")
                    .build();
        }

        return Response.ok(res.toString(), MediaType.APPLICATION_JSON).build();
    }

    @POST
    @Path("/getcartitemstock")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response getCartItemStock(String body) {

        JSONObject res = new JSONObject();
        res.put("success", false);

        try {
            JSONObject req = new JSONObject(body);
            JSONArray items = req.getJSONArray("items");

            if (items.length() == 0) {
                res.put("success", true);
                res.put("data", new JSONArray());
                return Response.ok(res.toString(), MediaType.APPLICATION_JSON).build();
            }

            Connection conn = new _routine()._connect("wawa2", _global.FILE_CONFIG("DATA"));

            String sql
                    = "WITH input_items AS ( "
                    + "   SELECT "
                    + "       i->>'item_code' AS item_code, "
                    + "       i->>'unit_code' AS unit_code "
                    + "   FROM jsonb_array_elements(?::jsonb) AS i "
                    + "), stock AS ( "
                    + "   SELECT ic_code, SUM(balance_qty) sum_qty "
                    + "   FROM sml_ic_function_stock_balance_warehouse_location( "
                    + "       'NOW()', "
                    + "       (SELECT string_agg(DISTINCT item_code, ',') FROM input_items), "
                    + "       'MMA01', '' "
                    + "   ) "
                    + "   WHERE balance_qty > 0 "
                    + "   GROUP BY ic_code "
                    + ") "
                    + "SELECT "
                    + "   i.item_code, "
                    + "   i.unit_code, "
                    + "   TRUNC(COALESCE(s.sum_qty,0) / NULLIF(u.ratio,0)) AS balance_qty "
                    + "FROM input_items i "
                    + "LEFT JOIN stock s ON s.ic_code = i.item_code "
                    + "LEFT JOIN ic_unit_use u ON u.ic_code = i.item_code AND u.code = i.unit_code";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, items.toString());   // ✅ bind แค่ตัวเดียว

            ResultSet rs = ps.executeQuery();
            JSONArray arr = new JSONArray();

            while (rs.next()) {
                JSONObject o = new JSONObject();
                o.put("item_code", rs.getString("item_code"));
                o.put("unit_code", rs.getString("unit_code"));
                o.put("balance_qty", rs.getInt("balance_qty"));
                arr.put(o);
            }

            rs.close();
            ps.close();
            conn.close();

            res.put("success", true);
            res.put("data", arr);

        } catch (Exception e) {
            return Response.status(400).entity(e.getMessage()).build();
        }

        return Response.ok(res.toString(), MediaType.APPLICATION_JSON).build();
    }

    @GET
    @Path("/getcartorder")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getCartConfirm(
            @QueryParam("cust_code") String custCode,
            @QueryParam("page") @DefaultValue("1") int page,
            @QueryParam("page_size") @DefaultValue("20") int pageSize) {

        String strProvider = "DATA";
        String strDatabaseName = "wawa2";

        JSONObject res = new JSONObject();
        res.put("success", false);

        if (custCode == null || custCode.trim().isEmpty()) {
            return Response.status(400)
                    .entity("{\"error\":\"cust_code is required\"}")
                    .build();
        }

        int offset = (page - 1) * pageSize;

        Connection conn = null;
        PreparedStatement ps = null;
        PreparedStatement psCount = null;
        ResultSet rs = null;

        try {
            conn = new _routine()._connect(
                    strDatabaseName.toLowerCase(),
                    _global.FILE_CONFIG(strProvider)
            );

            /* ================= TOTAL COUNT ================= */
            String countSql
                    = "SELECT COUNT(*) AS total_count "
                    + "FROM ws_cart_order_temp "
                    + "WHERE cust_code = ?";

            psCount = conn.prepareStatement(countSql);
            psCount.setString(1, custCode);

            ResultSet rsCount = psCount.executeQuery();
            int totalCount = 0;
            if (rsCount.next()) {
                totalCount = rsCount.getInt("total_count");
            }
            rsCount.close();

            /* ================= DATA QUERY ================= */
            String sql
                    = "SELECT "
                    + "    w.*, "
                    + "    COALESCE(i.tax_type, 0) AS tax_type "
                    + "FROM ws_cart_order_temp w "
                    + "LEFT JOIN ic_inventory i ON i.code = w.item_code "
                    + "WHERE w.cust_code = ? "
                    + "ORDER BY w.item_code "
                    + "LIMIT ? OFFSET ?";

            ps = conn.prepareStatement(sql);
            ps.setString(1, custCode);
            ps.setInt(2, pageSize);
            ps.setInt(3, offset);

            rs = ps.executeQuery();

            JSONArray data = new JSONArray();

            while (rs.next()) {

                JSONObject obj = new JSONObject();
                obj.put("tax_type", rs.getString("tax_type"));
                obj.put("cust_code", rs.getString("cust_code"));
                obj.put("guid_code", rs.getString("guid_code"));
                obj.put("item_code", rs.getString("item_code"));
                obj.put("item_name", rs.getString("item_name"));
                obj.put("unit_code", rs.getString("unit_code"));
                obj.put("item_type", rs.getString("item_type"));
                obj.put("barcode", rs.getString("barcode"));
                obj.put("qty", rs.getBigDecimal("qty"));
                obj.put("price", rs.getBigDecimal("price"));
                obj.put("wh_code", rs.getString("wh_code"));
                obj.put("shelf_code", rs.getString("shelf_code"));
                obj.put("creator_code", rs.getString("creator_code"));
                obj.put("create_datetime", rs.getString("create_datetime"));
                obj.put("stand_value", rs.getBigDecimal("stand_value"));
                obj.put("divide_value", rs.getBigDecimal("divide_value"));
                obj.put("ratio", rs.getBigDecimal("ratio"));

                /* ====== ราคา confirm (logic เดิม) ====== */
                if (!"3".equals(rs.getString("item_type"))) {
                    obj.put("price_confirm", "0");
                } else {
                    obj.put("price_confirm", rs.getBigDecimal("price"));
                }

                data.put(obj);
            }

            res.put("success", true);
            res.put("page", page);
            res.put("page_size", pageSize);
            res.put("total_count", totalCount);
            res.put("data", data);

        } catch (Exception ex) {
            return Response.status(500)
                    .entity("{\"error\":\"" + ex.getMessage() + "\"}")
                    .build();
        } finally {
            try {
                if (rs != null) {
                    rs.close();
                }
            } catch (Exception e) {
            }
            try {
                if (ps != null) {
                    ps.close();
                }
            } catch (Exception e) {
            }
            try {
                if (psCount != null) {
                    psCount.close();
                }
            } catch (Exception e) {
            }
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (Exception e) {
            }
        }

        return Response.ok(res.toString(), MediaType.APPLICATION_JSON).build();
    }

    @POST
    @Path("/getcartorderprice")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response getCartOrderPrice(String body) {

        JSONObject res = new JSONObject();
        res.put("success", false);

        try {
            JSONObject req = new JSONObject(body);
            String custCode = req.getString("cust_code");
            JSONArray items = req.getJSONArray("items");

            JSONArray result = new JSONArray();

            for (int i = 0; i < items.length(); i++) {
                JSONObject it = items.getJSONObject(i);

                String itemCode = it.getString("item_code");
                String unitCode = it.getString("unit_code");
                String qty = it.get("qty").toString();
                String itemType = it.getString("item_type");

                JSONObject o = new JSONObject();
                o.put("item_code", itemCode);
                o.put("unit_code", unitCode);

                BigDecimal priceConfirm = BigDecimal.ZERO;

                // 🔹 สินค้าปกติ
                if (!"3".equals(itemType)) {

                    JSONObject priceRes = getProductPriceLocal(
                            itemCode,
                            unitCode,
                            qty,
                            custCode
                    );

                    JSONArray arr = priceRes.optJSONArray("data");
                    if (arr != null && arr.length() > 0) {
                        priceConfirm = new BigDecimal(
                                arr.getJSONObject(0).optString("price", "0")
                        );
                    }

                } else {
                    // item_type = 3
                    priceConfirm = new BigDecimal(it.optString("price", "0"));
                }

                o.put("price_confirm", priceConfirm);
                result.put(o);
            }

            res.put("success", true);
            res.put("data", result);

        } catch (Exception e) {
            return Response.status(400)
                    .entity("{\"error\":\"" + e.getMessage() + "\"}")
                    .build();
        }

        return Response.ok(res.toString(), MediaType.APPLICATION_JSON).build();
    }

    @GET
    @Path("/getcartfinalsummary")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getCartFinalSummary(
            @QueryParam("cust_code") String strCustCode) {

        String strProvider = "DATA";
        String strDatabaseName = "wawa2";

        JSONObject res = new JSONObject();
        res.put("success", false);

        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            _routine routine = new _routine();
            conn = routine._connect(
                    strDatabaseName.toLowerCase(),
                    _global.FILE_CONFIG(strProvider)
            );

            String sql
                    = "SELECT cust_code, item_code, item_name, unit_code, item_type, qty, price "
                    + "FROM ws_cart_order_temp "
                    + "WHERE cust_code = '" + strCustCode + "'";

            stmt = conn.createStatement(
                    ResultSet.TYPE_SCROLL_INSENSITIVE,
                    ResultSet.CONCUR_READ_ONLY
            );
            rs = stmt.executeQuery(sql);

            int totalItems = 0;
            BigDecimal totalQty = BigDecimal.ZERO;
            BigDecimal totalPrice = BigDecimal.ZERO;

            while (rs.next()) {
                totalItems++;

                BigDecimal qty = rs.getBigDecimal("qty");
                totalQty = totalQty.add(qty);

                BigDecimal priceConfirm = BigDecimal.ZERO;

                // 🔹 สินค้าปกติ → คำนวณราคาจาก function
                if (!"3".equals(rs.getString("item_type"))) {

                    JSONObject priceRes = getProductPriceLocal(
                            rs.getString("item_code"),
                            rs.getString("unit_code"),
                            qty.toPlainString(),
                            strCustCode
                    );

                    JSONArray priceArr = priceRes.optJSONArray("data");
                    if (priceArr != null && priceArr.length() > 0) {
                        JSONObject priceObj = priceArr.optJSONObject(0);
                        if (priceObj != null) {
                            priceConfirm = new BigDecimal(
                                    priceObj.optString("price", "0")
                            );
                        }
                    }

                } else {
                    // 🔹 สินค้าชุด (item_type = 3)
                    priceConfirm = rs.getBigDecimal("price");
                }

                totalPrice = totalPrice.add(priceConfirm.multiply(qty));
            }

            JSONObject data = new JSONObject();
            data.put("total_items", totalItems);
            data.put("total_qty", totalQty);
            data.put("total_price", totalPrice);

            res.put("success", true);
            res.put("data", data);

        } catch (Exception e) {
            return Response.status(400)
                    .entity("{\"error\":\"" + e.getMessage() + "\"}")
                    .build();
        } finally {
            try {
                if (rs != null) {
                    rs.close();
                }
            } catch (Exception e) {
            }
            try {
                if (stmt != null) {
                    stmt.close();
                }
            } catch (Exception e) {
            }
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (Exception e) {
            }
        }

        return Response.ok(res.toString(), MediaType.APPLICATION_JSON).build();
    }

//    @POST
//    @Path("/sendorder")
//    public Response sendOrderSO(String data) throws Exception {
//        JSONObject __objResponse = new JSONObject();
//        __objResponse.put("success", false);
//        try {
//
//            String doc_date = "";
//            String send_date = "";
//            String send_day = "";
//            String doc_no = "";
//            String cust_code = "";
//            String branch_code = "";
//            String send_type = "";
//            String vat_rate = "0";
//            String total_value = "0";
//            String total_vat_value = "0";
//            String total_after_vat = "0";
//            String total_except_vat = "0";
//            String total_amount = "0";
//            String total_before_vat = "0";
//            String doc_time = "";
//            String address = "";
//            String address_name = "";
//            String creator_code = "";
//            String telephone = "";
//            String discount = "";
//            String discount_amount = "";
//            String total_discount = "0";
//            String remark = "";
//            String inquiry_type = "";
//            String vat_type = "";
//            String logistic_area = "";
//            String latitude = "";
//            String emp_code = "";
//            String credit_day = "";
//            String credit_date = "";
//            JSONArray items = new JSONArray();
//            JSONArray wh_list = new JSONArray();
//            if (data != null) {
//                JSONObject objJSData = new JSONObject(data);
//                doc_date = objJSData.has("doc_date") ? objJSData.getString("doc_date") : "";
//                send_date = objJSData.has("send_date") ? objJSData.getString("send_date") : doc_date;
//                send_day = objJSData.has("send_day") ? objJSData.getString("send_day") : "0";
//                send_type = objJSData.has("send_type") ? objJSData.getString("send_type") : "0";
//                doc_time = objJSData.has("doc_time") ? objJSData.getString("doc_time") : "";
//                credit_day = objJSData.has("credit_day") ? objJSData.getString("credit_day") : "0";
//                credit_date = objJSData.has("credit_date") ? objJSData.getString("credit_date") : doc_date;
//                doc_no = objJSData.has("doc_no") ? objJSData.getString("doc_no") : "";
//                cust_code = objJSData.has("cust_code") ? objJSData.getString("cust_code") : "";
//                branch_code = "0000";
//                vat_rate = "7";
//                total_value = objJSData.has("total_value") ? objJSData.getString("total_value") : "0";
//                total_except_vat = objJSData.has("total_except_vat") ? objJSData.getString("total_except_vat") : "0";
//                total_after_vat = objJSData.has("total_after_vat") ? objJSData.getString("total_after_vat") : "0";
//                total_amount = objJSData.has("total_amount") ? objJSData.getString("total_amount") : "0";
//                total_before_vat = (Float.parseFloat(total_after_vat) * 100 / (100 + Float.parseFloat(vat_rate))) + "";
//                total_vat_value = (Float.parseFloat(total_after_vat) - Float.parseFloat(total_before_vat)) + "";
//                address = objJSData.has("address") ? objJSData.getString("address") : "";
//                address_name = objJSData.has("address_name") ? objJSData.getString("address_name") : "";
//                emp_code = objJSData.has("emp_code") ? objJSData.getString("emp_code") : "";
//                creator_code = objJSData.has("cust_code") ? objJSData.getString("cust_code") : "";
//                telephone = objJSData.has("telephone") ? objJSData.getString("telephone") : "";
//                total_discount = "0";
//                remark = objJSData.has("remark") ? objJSData.getString("remark") : "";
//                inquiry_type = "0";
//                vat_type = "1";
//                logistic_area = "";
//                latitude = "0";
//                if (objJSData.has("items")) {
//                    items = objJSData.getJSONArray("items");
//                }
//            }
//
//            UUID uuid = UUID.randomUUID();
//            String strGUID = uuid.toString();
//            String strProvider = "DATA";
//            String strDatabaseName = "wawa2";
//
//            if (cust_code.equals("")) {
//                return Response.status(400).entity("{ERROR: Customer Code Not Found}").build();
//            }
//
//            StringBuilder __result = new StringBuilder();
//            _routine __routine = new _routine();
//            Connection __conn = __routine._connect(strDatabaseName, _global.FILE_CONFIG(strProvider));
//
//            String expier_date = doc_date;
//            String expire_day = "0";
//            if (items.length() > 0) {
//
//                String __strQUERY0 = "select doc_no from ic_trans where doc_no = '" + doc_no + "' and doc_format_code = 'QT'";
//                System.out.println("__strQUERY0" + __strQUERY0);
//                Statement __stmt0;
//                ResultSet __rs0;
//                __stmt0 = __conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
//                __rs0 = __stmt0.executeQuery(__strQUERY0);
//                __rs0.next();
//                int row0 = __rs0.getRow();
//                System.out.println("row0 " + row0);
//                if (row0 == 0) {
//
//                    String __strQUERYMain = "insert into ic_trans "
//                            + "(inquiry_type,vat_type,trans_type,trans_flag,doc_date,doc_no,tax_doc_no,tax_doc_date,cust_code,branch_code,send_date,send_day,vat_rate,total_value,"
//                            + "total_vat_value,total_after_vat,total_amount,\n"
//                            + "total_before_vat,doc_time,doc_format_code,creator_code,sale_code,total_discount,remark,send_type,total_except_vat,credit_day,credit_date) "
//                            + "values "
//                            + "('" + inquiry_type + "','" + vat_type + "',2,30,'" + doc_date + "','" + doc_no + "','" + doc_no + "','" + doc_date + "','" + cust_code + "','','" + send_date + "','" + send_day + "','" + vat_rate + "','" + total_value + "','" + total_vat_value + "','" + total_after_vat + "','" + total_amount + "','" + total_before_vat + "','" + doc_time + "','QT','" + creator_code + "','" + emp_code + "','" + total_discount + "','" + remark + "','" + send_type + "','" + total_except_vat + "','" + credit_day + "','" + credit_date + "')";
//                    System.out.println("__strQUERYMain" + __strQUERYMain);
//                    Statement __stmtMain;
//                    __stmtMain = __conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
//                    __stmtMain.executeUpdate(__strQUERYMain);
//                    __stmtMain.close();
//
//                    String __strShipment = "insert into ic_trans_shipment (doc_no,doc_date,trans_flag,cust_code,transport_name,transport_address,transport_telephone,logistic_area,latitude) values "
//                            + "('" + doc_no + "','" + doc_date + "',30,'" + cust_code + "','" + address + "','" + address_name + "','" + telephone + "','" + logistic_area + "','" + latitude + "')";
//                    Statement __stmtShipment;
//                    System.out.println("" + __strShipment);
//                    __stmtShipment = __conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
//                    __stmtShipment.executeUpdate(__strShipment);
//                    __stmtShipment.close();
//
//                    String __strQUERYz = "delete from ic_trans_detail where doc_no = '" + doc_no + "' ";
//                    System.out.println("" + __strQUERYz);
//                    Statement __stmtz;
//                    __stmtz = __conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
//                    __stmtz.executeUpdate(__strQUERYz);
//                    __stmtz.close();
//                    StringBuilder __strQUERY1 = new StringBuilder();
//                    int linenumber = 0;
//                    for (int i = 0; i < items.length(); i++) {
//                        JSONObject objJSDataItem = items.getJSONObject(i);
//                        if (!objJSDataItem.get("item_type").toString().equals("3")) {
//                            linenumber++;
//                            __strQUERY1.append("insert into ic_trans_detail (set_ref_line,set_ref_price,set_ref_qty,item_type,item_code_main,ref_guid,price_set_ratio,inquiry_type,vat_type,trans_type,trans_flag,doc_date,doc_no,cust_code,item_code,item_name,unit_code,qty,price,sum_amount,line_number,remark,wh_code,shelf_code,stand_value,divide_value,ratio,doc_time,doc_date_calc,discount,discount_amount) values "
//                                    + "('','" + objJSDataItem.getString("price") + "',0,0,'','',0,'" + inquiry_type + "','" + vat_type + "',2,30,'" + doc_date + "','" + doc_no + "','" + cust_code + "','" + objJSDataItem.getString("item_code") + "','" + objJSDataItem.getString("item_name") + "','" + objJSDataItem.getString("unit_code") + "','" + objJSDataItem.getString("qty") + "','" + objJSDataItem.getString("price") + "','" + objJSDataItem.getString("sum_amount") + "',"
//                                    + "'" + linenumber + "','','" + objJSDataItem.getString("wh_code") + "','" + objJSDataItem.getString("shelf_code") + "','" + objJSDataItem.getString("stand_value") + "','" + objJSDataItem.getString("divide_value") + "','" + objJSDataItem.getString("ratio") + "','" + doc_time + "','" + doc_date + "','','0');");
//                        } else {
//                            UUID uuidx = UUID.randomUUID();
//                            String strGUIDx = uuidx.toString();
//                            JSONArray subitems = new JSONArray();
//                            linenumber++;
//                            __strQUERY1.append("insert into ic_trans_detail (set_ref_line,set_ref_price,set_ref_qty,item_type,item_code_main,ref_guid,price_set_ratio,inquiry_type,vat_type,trans_type,trans_flag,doc_date,doc_no,cust_code,item_code,item_name,unit_code,qty,price,sum_amount,line_number,remark,wh_code,shelf_code,stand_value,divide_value,ratio,doc_time,doc_date_calc,discount,discount_amount) values "
//                                    + "('',0,0,3,'','" + strGUIDx + "',0,'" + inquiry_type + "','" + vat_type + "',2,30,'" + doc_date + "','" + doc_no + "','" + cust_code + "','" + objJSDataItem.getString("item_code") + "','" + objJSDataItem.getString("item_name") + "','" + objJSDataItem.getString("unit_code") + "','" + objJSDataItem.getString("qty") + "','" + objJSDataItem.getString("price") + "','" + objJSDataItem.getString("sum_amount") + "',"
//                                    + "'" + linenumber + "','','" + objJSDataItem.getString("wh_code") + "','" + objJSDataItem.getString("shelf_code") + "','" + objJSDataItem.getString("stand_value") + "','" + objJSDataItem.getString("divide_value") + "','" + objJSDataItem.getString("ratio") + "','" + doc_time + "','" + doc_date + "','','0');");
//                            if (objJSDataItem.has("sub_item")) {
//                                subitems = objJSDataItem.getJSONArray("sub_item");
//                                for (int x = 0; x < subitems.length(); x++) {
//                                    linenumber++;
//                                    JSONObject objSubItem = subitems.getJSONObject(x);
//                                    __strQUERY1.append("insert into ic_trans_detail (set_ref_line,set_ref_price,set_ref_qty,item_type,item_code_main,ref_guid,price_set_ratio,inquiry_type,vat_type,trans_type,trans_flag,doc_date,doc_no,cust_code,item_code,item_name,unit_code,qty,price,sum_amount,line_number,remark,wh_code,shelf_code,stand_value,divide_value,ratio,doc_time,doc_date_calc,discount,discount_amount) values "
//                                            + "('" + strGUIDx + "','" + objSubItem.get("price").toString() + "','" + objSubItem.get("qty").toString() + "',0,'" + objJSDataItem.getString("item_code") + "','','" + objSubItem.get("price_ratio").toString() + "','" + inquiry_type + "','" + vat_type + "',2,30,'" + doc_date + "','" + doc_no + "','" + cust_code + "','" + objSubItem.get("item_code").toString() + "','" + objSubItem.getString("item_name") + "','" + objSubItem.getString("unit_code") + "','" + (Float.parseFloat(objJSDataItem.getString("qty")) * Float.parseFloat(objSubItem.getString("qty"))) + "','" + objSubItem.getString("price") + "','" + (Float.parseFloat(objSubItem.getString("price")) * Float.parseFloat(objJSDataItem.getString("qty"))) + "',"
//                                            + "'" + linenumber + "','','" + objJSDataItem.getString("wh_code") + "','" + objJSDataItem.getString("shelf_code") + "','" + objSubItem.getString("stand_value") + "','" + objSubItem.getString("divide_value") + "','" + objSubItem.get("price_ratio").toString() + "','" + doc_time + "','" + doc_date + "','','0');");
//
//                                }
//
//                            }
//                        }
//
//                    }
//                    System.out.println("" + __strQUERY1);
//                    Statement __stmt1;
//                    __stmt1 = __conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
//                    __stmt1.executeUpdate(__strQUERY1.toString());
//                    __stmt1.close();
//
//                    String __strQUERYdelete = "delete from ws_cart_order_temp where cust_code = '" + cust_code + "'";
//
////                    System.out.println("" + __strQUERYdelete);
//                    Statement __stmtdelete;
//                    __stmtdelete = __conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
//                    __stmtdelete.executeUpdate(__strQUERYdelete);
//                    __stmtdelete.close();
//
//                    __objResponse.put("msg", "success");
//                    __objResponse.put("success", true);
//
//                    __rs0.close();
//                    __stmt0.close();
//                } else {
//                    __objResponse.put("msg", "Duplicate Doc No.");
//                    __objResponse.put("success", false);
//                }
//                __conn.close();
//            }
//        } catch (JSONException ex) {
//            return Response.status(400).entity("{ERROR: " + ex.getMessage() + "}").build();
//        }
//        return Response.ok(__objResponse.toString(), MediaType.APPLICATION_JSON).build();
//    }
    @POST
    @Path("/sendorder")
    public Response sendOrderSO(String data) {

        JSONObject res = new JSONObject();
        res.put("success", false);

        Connection conn = null;
        PreparedStatement psMain = null;
        PreparedStatement psDetail = null;

        try {

            JSONObject obj = new JSONObject(data);

            String doc_date = obj.optString("doc_date", "");
            String send_date = obj.optString("send_date", doc_date);
            String send_day = obj.optString("send_day", "0");
            String doc_no = obj.optString("doc_no", "");
            String cust_code = obj.optString("cust_code", "");
            String send_type = obj.optString("send_type", "0");
            String vat_rate = "7";
            String total_after_vat = obj.optString("total_after_vat", "0");
            String total_value = obj.optString("total_value", "0");
            String total_except_vat = obj.optString("total_except_vat", "0");
            String total_amount = obj.optString("total_amount", "0");
            String doc_time = obj.optString("doc_time", "");
            String remark = obj.optString("remark", "");
            String emp_code = obj.optString("emp_code", "");
            String credit_day = obj.optString("credit_day", "0");
            String credit_date = obj.optString("credit_date", doc_date);

            float total_before_vat
                    = (Float.parseFloat(total_after_vat) * 100)
                    / (100 + Float.parseFloat(vat_rate));

            float total_vat_value
                    = Float.parseFloat(total_after_vat) - total_before_vat;

            JSONArray items = obj.getJSONArray("items");

            _routine r = new _routine();
            conn = r._connect("wawa2", _global.FILE_CONFIG("DATA"));
            conn.setAutoCommit(false);

            /* ================= HEADER ================= */
            psMain = conn.prepareStatement(
                    "insert into ic_trans ("
                    + "inquiry_type,vat_type,trans_type,trans_flag,doc_date,doc_no,"
                    + "cust_code,send_date,send_day,vat_rate,total_value,"
                    + "total_vat_value,total_after_vat,total_amount,total_before_vat,"
                    + "doc_time,doc_format_code,creator_code,sale_code,total_discount,"
                    + "remark,send_type,total_except_vat,credit_day,credit_date"
                    + ") values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)"
            );

            psMain.setInt(1, 0);
            psMain.setInt(2, 1);
            psMain.setInt(3, 2);
            psMain.setInt(4, 30);
            psMain.setDate(
                    5,
                    java.sql.Date.valueOf(doc_date)
            );
            psMain.setString(6, doc_no);
            psMain.setString(7, cust_code);
            psMain.setDate(8, java.sql.Date.valueOf(send_date));
            psMain.setInt(9, Integer.parseInt(send_day));
            psMain.setDouble(10, Double.parseDouble(vat_rate));
            psMain.setDouble(11, Double.parseDouble(total_value));
            psMain.setFloat(12, total_vat_value);
            psMain.setDouble(13, Double.parseDouble(total_after_vat));
            psMain.setDouble(14, Double.parseDouble(total_amount));
            psMain.setFloat(15, total_before_vat);
            psMain.setString(16, doc_time);
            psMain.setString(17, "QT");
            psMain.setString(18, cust_code);
            psMain.setString(19, emp_code);
            psMain.setDouble(20, 0);
            psMain.setString(21, remark);
            psMain.setInt(22, Integer.parseInt(send_type));
            psMain.setDouble(23, Double.parseDouble(total_except_vat));
            psMain.setInt(24, Integer.parseInt(credit_day));
            psMain.setDate(25, java.sql.Date.valueOf(credit_date));
            psMain.executeUpdate();

            /* ================= DETAIL ================= */
            psDetail = conn.prepareStatement(
                    "insert into ic_trans_detail ("
                    + "set_ref_line,set_ref_price,set_ref_qty,item_type,item_code_main,ref_guid,"
                    + "price_set_ratio,inquiry_type,vat_type,trans_type,trans_flag,doc_date,doc_no,"
                    + "cust_code,item_code,item_name,unit_code,qty,price,sum_amount,line_number,"
                    + "remark,wh_code,shelf_code,stand_value,divide_value,ratio,doc_time,doc_date_calc,"
                    + "discount,discount_amount"
                    + ") values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)"
            );

            int line = 0;

            for (int i = 0; i < items.length(); i++) {

                JSONObject it = items.getJSONObject(i);

                if (!"3".equals(it.getString("item_type"))) {

                    line++;
                    bindDetail(
                            psDetail,
                            "",
                            new BigDecimal(it.get("price").toString()), // setRefPrice
                            BigDecimal.ZERO, // setRefQty
                            0,
                            "",
                            "",
                            BigDecimal.ZERO, // priceSetRatio
                            LocalDate.parse(doc_date), // docDate
                            doc_no,
                            cust_code,
                            it,
                            line,
                            doc_time
                    );

                } else {

                    String guid = UUID.randomUUID().toString();
                    line++;

                    bindDetail(
                            psDetail,
                            "",
                            BigDecimal.ZERO, // set_ref_price
                            BigDecimal.ZERO, // set_ref_qty
                            3, // item_type (ชุด)
                            "",
                            guid, // ref_guid
                            BigDecimal.ZERO, // price_set_ratio
                            LocalDate.parse(doc_date),// doc_date
                            doc_no,
                            cust_code,
                            it,
                            line,
                            doc_time
                    );

                    JSONArray subs = it.getJSONArray("sub_item");

                    for (int x = 0; x < subs.length(); x++) {

                        JSONObject sub = subs.getJSONObject(x);
                        line++;

                        float qty
                                = Float.parseFloat(it.get("qty").toString())
                                * Float.parseFloat(sub.get("qty").toString());

                        float sum
                                = Float.parseFloat(sub.get("price").toString())
                                * Float.parseFloat(it.get("qty").toString());

                        bindSubDetail(
                                psDetail,
                                guid,
                                it,
                                sub,
                                BigDecimal.valueOf(qty),
                                BigDecimal.valueOf(sum),
                                line,
                                LocalDate.parse(doc_date),
                                doc_no,
                                cust_code,
                                doc_time
                        );

                    }
                }
            }

            psDetail.executeBatch();
            conn.commit();

            res.put("success", true);
            return Response.ok(res.toString()).build();

        } catch (Exception e) {
            try {
                if (conn != null) {
                    conn.rollback();
                }
            } catch (Exception ex) {
            }
            return Response.status(400).entity(e.getMessage()).build();
        }
    }

    private void bindDetail(
            PreparedStatement ps,
            String setRefLine,
            BigDecimal setRefPrice,
            BigDecimal setRefQty,
            int itemType,
            String itemCodeMain,
            String refGuid,
            BigDecimal priceSetRatio,
            LocalDate docDate,
            String docNo,
            String custCode,
            JSONObject it,
            int lineNumber,
            String docTime
    ) throws Exception {

        int i = 1;

        ps.setString(i++, setRefLine);                     // set_ref_line
        ps.setBigDecimal(i++, setRefPrice);                // set_ref_price
        ps.setBigDecimal(i++, setRefQty);                  // set_ref_qty
        ps.setInt(i++, itemType);                          // item_type
        ps.setString(i++, itemCodeMain);                   // item_code_main
        ps.setString(i++, refGuid);                        // ref_guid
        ps.setBigDecimal(i++, priceSetRatio);              // price_set_ratio
        ps.setInt(i++, 0);                                 // inquiry_type
        ps.setInt(i++, 1);                                 // vat_type
        ps.setInt(i++, 2);                                 // trans_type
        ps.setInt(i++, 30);                                // trans_flag
        ps.setDate(i++, java.sql.Date.valueOf(docDate));   // doc_date
        ps.setString(i++, docNo);                          // doc_no
        ps.setString(i++, custCode);                       // cust_code
        ps.setString(i++, it.getString("item_code"));      // item_code
        ps.setString(i++, it.getString("item_name"));      // item_name
        ps.setString(i++, it.getString("unit_code"));      // unit_code
        ps.setBigDecimal(i++, new BigDecimal(it.get("qty").toString()));   // qty
        ps.setBigDecimal(i++, new BigDecimal(it.get("price").toString())); // price
        ps.setBigDecimal(i++, new BigDecimal(it.get("sum_amount").toString())); // sum_amount
        ps.setInt(i++, lineNumber);                        // line_number
        ps.setString(i++, "");                             // remark
        ps.setString(i++, it.getString("wh_code"));        // wh_code
        ps.setString(i++, it.getString("shelf_code"));     // shelf_code
        ps.setBigDecimal(i++, new BigDecimal(it.get("stand_value").toString())); // stand_value
        ps.setBigDecimal(i++, new BigDecimal(it.get("divide_value").toString())); // divide_value
        ps.setBigDecimal(i++, new BigDecimal(it.get("ratio").toString())); // ratio
        ps.setString(i++, docTime);                        // doc_time
        ps.setDate(i++, java.sql.Date.valueOf(docDate));   // doc_date_calc
        ps.setString(i++, "");                             // discount
        ps.setBigDecimal(i++, BigDecimal.ZERO);            // discount_amount

        ps.addBatch();
    }

    private void bindSubDetail(
            PreparedStatement ps,
            String refGuid,
            JSONObject setItem,
            JSONObject subItem,
            BigDecimal qty,
            BigDecimal sumAmount,
            int lineNumber,
            LocalDate docDate,
            String docNo,
            String custCode,
            String docTime
    ) throws Exception {

        int i = 1;

        ps.setString(i++, refGuid);                             // set_ref_line
        ps.setBigDecimal(i++, new BigDecimal(subItem.get("price").toString())); // set_ref_price
        ps.setBigDecimal(i++, new BigDecimal(subItem.get("qty").toString()));   // set_ref_qty
        ps.setInt(i++, 0);                                      // item_type
        ps.setString(i++, setItem.getString("item_code"));     // item_code_main
        ps.setString(i++, "");                                  // ref_guid
        ps.setBigDecimal(i++, new BigDecimal(subItem.get("price_ratio").toString())); // price_set_ratio
        ps.setInt(i++, 0);                                      // inquiry_type
        ps.setInt(i++, 1);                                      // vat_type
        ps.setInt(i++, 2);                                      // trans_type
        ps.setInt(i++, 30);                                     // trans_flag
        ps.setDate(i++, java.sql.Date.valueOf(docDate));        // doc_date
        ps.setString(i++, docNo);                               // doc_no
        ps.setString(i++, custCode);                            // cust_code
        ps.setString(i++, subItem.getString("item_code"));     // item_code
        ps.setString(i++, subItem.getString("item_name"));     // item_name
        ps.setString(i++, subItem.getString("unit_code"));     // unit_code
        ps.setBigDecimal(i++, qty);                             // qty
        ps.setBigDecimal(i++, new BigDecimal(subItem.get("price").toString())); // price
        ps.setBigDecimal(i++, sumAmount);                       // sum_amount
        ps.setInt(i++, lineNumber);                             // line_number
        ps.setString(i++, "");                                  // remark
        ps.setString(i++, setItem.getString("wh_code"));       // wh_code
        ps.setString(i++, setItem.getString("shelf_code"));    // shelf_code
        ps.setBigDecimal(i++, new BigDecimal(subItem.get("stand_value").toString())); // stand_value
        ps.setBigDecimal(i++, new BigDecimal(subItem.get("divide_value").toString())); // divide_value
        ps.setBigDecimal(i++, new BigDecimal(subItem.get("price_ratio").toString()));  // ratio
        ps.setString(i++, docTime);                             // doc_time
        ps.setDate(i++, java.sql.Date.valueOf(docDate));        // doc_date_calc
        ps.setString(i++, "");                                  // discount
        ps.setBigDecimal(i++, BigDecimal.ZERO);                 // discount_amount

        ps.addBatch();
    }

    @POST
    @Path("/pay")
    public Response updateTrans(String data) throws Exception {
        JSONObject __objResponse = new JSONObject();
        __objResponse.put("success", false);
        try {

            String doc_date = "";
            String send_date = "";
            String doc_no_rc = "";
            String cust_code = "";
            String branch_code = "";
            String send_type = "";
            String vat_rate = "0";

            String doc_time = "";
            String address = "";
            String address_name = "";
            String creator_code = "";
            String telephone = "";
            String discount = "";
            String discount_amount = "";
            String total_discount = "0";
            String remark = "";
            String inquiry_type = "";
            String vat_type = "";
            String logistic_area = "";
            String latitude = "";
            String emp_code = "";

            String cash_amount = "";
            String tranfer_amount = "";
            String credit_amount = "";
            String card_amount = "";
            String partial_pay = "0";
            String wallet_amount = "0";
            String total_amount = "0";
            String trans_number = "0";
            String pay_amount = "0";
            String no_approved = "0";
            JSONArray items = new JSONArray();
            JSONArray payments = new JSONArray();
            JSONArray docList = new JSONArray();
            JSONArray wh_list = new JSONArray();
            if (data != null) {
                JSONObject objJSData = new JSONObject(data);

                doc_no_rc = objJSData.has("doc_no") ? objJSData.getString("doc_no") : "";
                doc_time = objJSData.has("doc_time") ? objJSData.getString("doc_time") : "";
                cust_code = objJSData.has("cust_code") ? objJSData.getString("cust_code") : "";
                doc_date = objJSData.has("doc_date") ? objJSData.getString("doc_date") : "";
                wallet_amount = objJSData.has("wallet_amount") ? objJSData.get("wallet_amount").toString() : "0";
                total_amount = objJSData.has("total_amount") ? objJSData.get("total_amount").toString() : "0";
                trans_number = objJSData.has("trans_number") ? objJSData.get("trans_number").toString() : "0";
                no_approved = objJSData.has("no_approved") ? objJSData.get("no_approved").toString() : "0";
                branch_code = "0000";
                vat_rate = "7";

                address = "";
                address_name = "";
                emp_code = objJSData.has("emp_code") ? objJSData.getString("emp_code") : "";
                creator_code = objJSData.has("emp_code") ? objJSData.getString("emp_code") : "";
                telephone = "";
                total_discount = "0";
                remark = objJSData.has("remark") ? objJSData.getString("remark") : "";
                inquiry_type = "1";
                vat_type = "1";
                logistic_area = "";
                latitude = "0";

                if (objJSData.has("doc_detail")) {
                    docList = objJSData.getJSONArray("doc_detail");
                }

            }

            UUID uuid = UUID.randomUUID();
            String strGUID = uuid.toString();
            String strProvider = "DATA";
            String strDatabaseName = "wawa2";

            StringBuilder __result = new StringBuilder();
            _routine __routine = new _routine();
            Connection __conn = __routine._connect(strDatabaseName, _global.FILE_CONFIG(strProvider));
            String credit_day = "0";
            String credit_date = doc_date;
            String expier_date = doc_date;
            String expire_day = "0";
            if (docList.length() > 0) {

                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyMMddHHmm");
                String dateTime = LocalDateTime.now().format(formatter);
                Random random = new Random();
                int randomNumber = 1000 + random.nextInt(9000);

                String doc_format = "WRC";
                // doc_no_rc = doc_format + dateTime + "-" + randomNumber;

                String __strQUERYCBz = "delete from ap_ar_trans_detail where doc_no = '" + doc_no_rc + "' ;delete from ap_ar_trans where doc_no = '" + doc_no_rc + "' ;delete from cb_trans where doc_no = '" + doc_no_rc + "';delete from cb_trans_detail where doc_no = '" + doc_no_rc + "' ; ";
                System.out.println("" + __strQUERYCBz);
                Statement __stmtzcbz;
                __stmtzcbz = __conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
                __stmtzcbz.executeUpdate(__strQUERYCBz);
                __stmtzcbz.close();

                String __strQUERYArDetail = "";
                for (int i = 0; i < docList.length(); i++) {
                    JSONObject objJSDataItem = docList.getJSONObject(i);

                    String _deptamount = "";
                    String _balance_ref = "";
                    System.out.println("objJSDataItem.get(\"trans_flag\").toString() " + objJSDataItem.get("trans_flag").toString());
                    String __strQUERYMainx = "update ic_trans set used_status_2='1' where doc_no = '" + objJSDataItem.getString("doc_no") + "' and trans_flag = 44 ;";
                    System.out.println("__strQUERYMain" + __strQUERYMainx);
                    Statement __stmtMainx;
                    __stmtMainx = __conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
                    __stmtMainx.executeUpdate(__strQUERYMainx);
                    __stmtMainx.close();

                    _deptamount = objJSDataItem.get("total_amount").toString();
                    _balance_ref = objJSDataItem.get("total_amount").toString();

                    __strQUERYArDetail += "insert into ap_ar_trans_detail (trans_type,trans_flag,doc_date,doc_no,billing_no,billing_date,due_date,sum_debt_amount,sum_pay_money,balance_ref,calc_flag,line_number,bill_type) values "
                            + "(2,239,'" + doc_date + "','" + doc_no_rc + "','" + objJSDataItem.getString("doc_no") + "','" + objJSDataItem.getString("doc_date") + "','" + doc_date + "','" + _deptamount + "','" + _deptamount + "','" + _balance_ref + "',0,'" + i + "','44');";

                }
                System.out.println("" + __strQUERYArDetail);
                if (!__strQUERYArDetail.equals("")) {
                    Statement __stmtAr;
                    __stmtAr = __conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
                    __stmtAr.executeUpdate(__strQUERYArDetail);
                    __stmtAr.close();
                }

                String __strApAr = "insert into ap_ar_trans (trans_type,trans_flag,doc_date,doc_time,doc_no,doc_format_code,cust_code,branch_code,total_net_value,creator_code) values "
                        + "(2,239,'" + doc_date + "','" + doc_time + "','" + doc_no_rc + "','EE','" + cust_code + "','" + branch_code + "','" + total_amount + "','" + creator_code + "');";

                Statement __stmtApAr;
                System.out.println("" + __strApAr);
                __stmtApAr = __conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
                __stmtApAr.executeUpdate(__strApAr);
                __stmtApAr.close();

                String __strCbBalance = "insert into cb_trans (trans_type,trans_flag,doc_no,doc_date,doc_time,ap_ar_code,pay_type,doc_format_code,total_amount,total_net_amount,total_amount_pay,wallet_amount) values "
                        + "(2,239,'" + doc_no_rc + "','" + doc_date + "','" + doc_time + "','" + cust_code + "',1,'EE','" + total_amount + "','" + wallet_amount + "','" + wallet_amount + "','" + wallet_amount + "');";
                Statement __stmtCbBalance;
                System.out.println("" + __strCbBalance);
                __stmtCbBalance = __conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
                __stmtCbBalance.executeUpdate(__strCbBalance);
                __stmtCbBalance.close();

                String __strQUERYPayAr = "";

                __strQUERYPayAr = "insert into cb_trans_detail (trans_type,trans_flag,doc_no,doc_date,doc_time,trans_number,credit_card_type,amount,sum_amount,doc_type,ap_ar_code,trans_number_type,ap_ar_type,ref1,no_approved) values "
                        + "(2,239,'" + doc_no_rc + "','" + doc_date + "','" + doc_time + "','" + trans_number + "','NONE','" + wallet_amount + "','" + wallet_amount + "','21','" + cust_code + "',1,1,'" + doc_no_rc + "','" + no_approved + "');";

                System.out.println("" + __strQUERYPayAr);
                Statement __stmtPayAr;
                __stmtPayAr = __conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
                __stmtPayAr.executeUpdate(__strQUERYPayAr);
                __stmtPayAr.close();

                __objResponse.put("msg", "success");
                __objResponse.put("success", true);

                __conn.close();
            }
        } catch (JSONException ex) {
            return Response.status(400).entity("{ERROR: " + ex.getMessage() + "}").build();
        }
        return Response.ok(__objResponse.toString(), MediaType.APPLICATION_JSON).build();
    }

//    @POST
//    @Path("/cancelOrder")
//    public Response cancelOrder(String data) throws Exception {
//        JSONObject __objResponse = new JSONObject();
//        __objResponse.put("success", false);
//        try {
//
//            String doc_date = "";
//            String doc_ref = "";
//            String send_date = "";
//            String doc_no = "";
//            String cust_code = "";
//            String branch_code = "";
//            String send_type = "";
//            String vat_rate = "0";
//            String total_value = "0";
//            String total_vat_value = "0";
//            String total_after_vat = "0";
//            String total_amount = "0";
//            String total_before_vat = "0";
//            String doc_time = "";
//            String address = "";
//            String address_name = "";
//            String creator_code = "";
//            String telephone = "";
//            String discount = "";
//            String discount_amount = "";
//            String total_discount = "0";
//            String remark = "";
//            String inquiry_type = "";
//            String vat_type = "";
//            String logistic_area = "";
//            String latitude = "";
//            String emp_code = "";
//            JSONArray items = new JSONArray();
//            JSONArray wh_list = new JSONArray();
//            if (data != null) {
//                JSONObject objJSData = new JSONObject(data);
//                doc_date = objJSData.has("doc_date") ? objJSData.getString("doc_date") : "";
//                send_date = objJSData.has("doc_date") ? objJSData.getString("doc_date") : "";
//                send_type = objJSData.has("send_type") ? objJSData.getString("send_type") : "0";
//                doc_time = objJSData.has("doc_time") ? objJSData.getString("doc_time") : "";
//                doc_ref = objJSData.has("doc_ref") ? objJSData.getString("doc_ref") : "";
//                doc_no = objJSData.has("doc_no") ? objJSData.getString("doc_no") : "";
//                cust_code = objJSData.has("cust_code") ? objJSData.getString("cust_code") : "";
//                branch_code = "0000";
//                vat_rate = "7";
//                total_value = objJSData.has("total_value") ? objJSData.getString("total_value") : "0";
//                total_after_vat = objJSData.has("total_amount") ? objJSData.getString("total_amount") : "0";
//                total_amount = objJSData.has("total_amount") ? objJSData.getString("total_amount") : "0";
//                total_before_vat = (Float.parseFloat(total_after_vat) * 100 / (100 + Float.parseFloat(vat_rate))) + "";
//                total_vat_value = (Float.parseFloat(total_after_vat) - Float.parseFloat(total_before_vat)) + "";
////                address = objJSData.has("address") ? objJSData.getString("address") : "";
//                emp_code = objJSData.has("emp_code") ? objJSData.getString("emp_code") : "";
//                creator_code = objJSData.has("cust_code") ? objJSData.getString("cust_code") : "";
//                telephone = objJSData.has("telephone") ? objJSData.getString("telephone") : "";
//                total_discount = "0";
//                remark = objJSData.has("remark") ? objJSData.getString("remark") : "";
//                inquiry_type = "0";
//                vat_type = "1";
//                logistic_area = "";
//                latitude = "";
//                if (objJSData.has("items")) {
//                    items = objJSData.getJSONArray("items");
//                }
//            }
//
//            UUID uuid = UUID.randomUUID();
//            String strGUID = uuid.toString();
//            String strProvider = "DATA";
//            String strDatabaseName = "wawa2";
//
//            StringBuilder __result = new StringBuilder();
//            _routine __routine = new _routine();
//            Connection __conn = __routine._connect(strDatabaseName, _global.FILE_CONFIG(strProvider));
//            String credit_day = "0";
//            String credit_date = doc_date;
//            String expier_date = doc_date;
//            String expire_day = "0";
//            if (items.length() > 0) {
//
//                String __strQUERY0 = "select doc_no from ic_trans where doc_no = '" + doc_no + "' and doc_format_code = 'SOC'";
//                System.out.println("__strQUERY0" + __strQUERY0);
//                Statement __stmt0;
//                ResultSet __rs0;
//                __stmt0 = __conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
//                __rs0 = __stmt0.executeQuery(__strQUERY0);
//                __rs0.next();
//                int row0 = __rs0.getRow();
//                System.out.println("row0 " + row0);
//                if (row0 == 0) {
//
//                    String __strQUERYMain = "insert into ic_trans "
//                            + "(inquiry_type,vat_type,trans_type,trans_flag,doc_date,doc_no,doc_ref,tax_doc_no,tax_doc_date,cust_code,branch_code,send_date,vat_rate,total_value,"
//                            + "total_vat_value,total_after_vat,total_amount,\n"
//                            + "total_before_vat,doc_time,doc_format_code,creator_code,sale_code,total_discount,remark,send_type) "
//                            + "values "
//                            + "('" + inquiry_type + "','" + vat_type + "',2,31,'" + doc_date + "','" + doc_no + "','" + doc_ref + "','" + doc_no + "','" + doc_date + "','" + cust_code + "','','" + send_date + "','" + vat_rate + "','" + total_value + "','" + total_vat_value + "','" + total_after_vat + "','" + total_amount + "','" + total_before_vat + "','" + doc_time + "','SOC','" + creator_code + "','" + emp_code + "','" + total_discount + "','" + remark + "','" + send_type + "')";
//                    System.out.println("__strQUERYMain" + __strQUERYMain);
//                    Statement __stmtMain;
//                    __stmtMain = __conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
//                    __stmtMain.executeUpdate(__strQUERYMain);
//                    __stmtMain.close();
//
//                    String __strQUERYz = "delete from ic_trans_detail where doc_no = '" + doc_no + "' ";
//                    System.out.println("" + __strQUERYz);
//                    Statement __stmtz;
//                    __stmtz = __conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
//                    __stmtz.executeUpdate(__strQUERYz);
//                    __stmtz.close();
//
//                    for (int i = 0; i < items.length(); i++) {
//                        JSONObject objJSDataItem = items.getJSONObject(i);
//
//                        String __strQUERY1 = "insert into ic_trans_detail (inquiry_type,vat_type,trans_type,trans_flag,doc_date,doc_no,cust_code,item_code,item_name,unit_code,qty,price,sum_amount,line_number,remark,wh_code,shelf_code,stand_value,divide_value,ratio,doc_time,doc_date_calc,discount,discount_amount) values "
//                                + "('" + inquiry_type + "','" + vat_type + "',2,31,'" + doc_date + "','" + doc_no + "','" + cust_code + "','" + objJSDataItem.getString("item_code") + "','" + objJSDataItem.getString("item_name") + "','" + objJSDataItem.getString("unit_code") + "','" + objJSDataItem.getString("qty") + "','" + objJSDataItem.getString("price") + "','" + objJSDataItem.getString("sum_amount") + "',"
//                                + "'" + i + "','','" + objJSDataItem.getString("wh_code") + "','" + objJSDataItem.getString("shelf_code") + "','" + objJSDataItem.getString("stand_value") + "','" + objJSDataItem.getString("divide_value") + "','" + objJSDataItem.getString("ratio") + "','" + doc_time + "','" + doc_date + "','','0');";
//                        System.out.println("" + __strQUERY1);
//                        Statement __stmt1;
//                        __stmt1 = __conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
//                        __stmt1.executeUpdate(__strQUERY1);
//                        __stmt1.close();
//
//                    }
//
//                    String __strShipment = "update ic_trans set last_status = 1 where doc_no = '" + doc_ref + "'";
//                    Statement __stmtShipment;
//                    __stmtShipment = __conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
//                    __stmtShipment.executeUpdate(__strShipment);
//                    __stmtShipment.close();
//
//                    __objResponse.put("msg", "success");
//                    __objResponse.put("success", true);
//
//                    __rs0.close();
//                    __stmt0.close();
//                } else {
//                    __objResponse.put("msg", "Duplicate Doc No.");
//                    __objResponse.put("success", false);
//                }
//                __conn.close();
//            }
//        } catch (JSONException ex) {
//            return Response.status(400).entity("{ERROR: " + ex.getMessage() + "}").build();
//        }
//        return Response.ok(__objResponse.toString(), MediaType.APPLICATION_JSON).build();
//    }
    @POST
    @Path("/cancelOrder")
    public Response cancelOrder(String data) {

        JSONObject res = new JSONObject();
        res.put("success", false);

        Connection conn = null;

        try {
            JSONObject obj = new JSONObject(data == null ? "{}" : data);

            // ===== payload (เหมือนเดิมได้ แต่ไม่ต้องมี items) =====
            String docDateStr = obj.optString("doc_date", "");
            String docTime = obj.optString("doc_time", "");
            String docNoSOC = obj.optString("doc_no", "");     // เลข SOC ที่จะสร้าง
            String docRefQT = obj.optString("doc_ref", "");    // QT ที่ต้องการยกเลิก
            String custCode = obj.optString("cust_code", "");
            String empCode = obj.optString("emp_code", "");
            String remark = obj.optString("remark", "");
            String sendTypeStr = obj.optString("send_type", "0"); // optional

            if (isBlank(docDateStr) || isBlank(docNoSOC) || isBlank(docRefQT) || isBlank(custCode)) {
                return Response.status(400)
                        .entity("{ERROR: doc_date, doc_no, doc_ref, cust_code are required}")
                        .build();
            }

            LocalDate cancelDocDate = LocalDate.parse(docDateStr);

            _routine r = new _routine();
            conn = r._connect("wawa2", _global.FILE_CONFIG("DATA"));
            conn.setAutoCommit(false);

            // 1) กัน SOC doc_no ซ้ำ (เพราะ PK = (doc_no, trans_flag))
            if (exists(conn,
                    "select 1 from ic_trans where doc_no = ? and trans_flag = 31 limit 1",
                    ps -> ps.setString(1, docNoSOC))) {

                conn.rollback();
                res.put("msg", "duplicate_doc_no");
                return Response.ok(res.toString(), MediaType.APPLICATION_JSON).build();
            }

            // 2) โหลด QT header (source of truth) และตรวจสถานะ
            QtHeader qt = loadQtHeader(conn, docRefQT, custCode);
            if (qt == null) {
                conn.rollback();
                res.put("msg", "ref_doc_not_found");
                return Response.ok(res.toString(), MediaType.APPLICATION_JSON).build();
            }
            if (qt.lastStatus == 1) {
                conn.rollback();
                res.put("msg", "already_cancelled");
                return Response.ok(res.toString(), MediaType.APPLICATION_JSON).build();
            }

            // 3) กันยิงซ้ำ: ถ้ามี SOC ที่อ้าง doc_ref นี้แล้ว
            if (exists(conn,
                    "select 1 from ic_trans where doc_ref = ? and trans_flag = 31 and doc_format_code = 'SOC' limit 1",
                    ps -> ps.setString(1, docRefQT))) {

                conn.rollback();
                res.put("msg", "already_cancelled");
                return Response.ok(res.toString(), MediaType.APPLICATION_JSON).build();
            }

            // 4) ต้องมีรายละเอียดใน QT จริง
            if (!exists(conn,
                    "select 1 from ic_trans_detail where doc_no = ? limit 1",
                    ps -> ps.setString(1, docRefQT))) {

                conn.rollback();
                res.put("msg", "ref_doc_has_no_detail");
                return Response.ok(res.toString(), MediaType.APPLICATION_JSON).build();
            }

            // 5) Insert SOC header (ใส่เท่าที่จำเป็น + ฟิลด์สำคัญ)
            //    ฟิลด์อื่น ๆ ใน ic_trans มี default อยู่แล้ว
            String sqlInsertSoc
                    = "insert into ic_trans ("
                    + "  trans_type, trans_flag, doc_date, doc_no, doc_ref, doc_ref_date, "
                    + "  tax_doc_no, tax_doc_date, inquiry_type, vat_type, cust_code, branch_code, "
                    + "  sale_code, send_type, send_day, send_date, credit_day, credit_date, "
                    + "  vat_rate, total_value, total_discount, total_vat_value, total_after_vat, "
                    + "  total_except_vat, total_amount, total_before_vat, "
                    + "  remark, doc_time, doc_format_code, creator_code "
                    + ") values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

            try (PreparedStatement psMain = conn.prepareStatement(sqlInsertSoc)) {
                int i = 1;

                psMain.setInt(i++, 2);                           // trans_type
                psMain.setInt(i++, 31);                          // trans_flag (SOC)

                psMain.setDate(i++, java.sql.Date.valueOf(cancelDocDate));// doc_date (SOC)
                psMain.setString(i++, docNoSOC);                 // doc_no (SOC)
                psMain.setString(i++, docRefQT);                 // doc_ref (QT)
                psMain.setDate(i++, java.sql.Date.valueOf(qt.docDate));   // doc_ref_date

                psMain.setString(i++, docNoSOC);                 // tax_doc_no (ตามแนวเดิม)
                psMain.setDate(i++, java.sql.Date.valueOf(cancelDocDate));// tax_doc_date

                psMain.setInt(i++, qt.inquiryType);              // inquiry_type
                psMain.setInt(i++, qt.vatType);                  // vat_type
                psMain.setString(i++, custCode);                 // cust_code
                psMain.setString(i++, qt.branchCode);            // branch_code

                psMain.setString(i++, isBlank(empCode) ? qt.saleCode : empCode); // sale_code
                psMain.setInt(i++, parseIntSafe(sendTypeStr, qt.sendType));      // send_type
                psMain.setInt(i++, qt.sendDay);                  // send_day
                psMain.setDate(i++, java.sql.Date.valueOf(qt.sendDate));  // send_date

                psMain.setInt(i++, qt.creditDay);                // credit_day
                psMain.setDate(i++, java.sql.Date.valueOf(qt.creditDate));// credit_date

                psMain.setBigDecimal(i++, qt.vatRate);           // vat_rate
                psMain.setBigDecimal(i++, qt.totalValue);        // total_value
                psMain.setBigDecimal(i++, qt.totalDiscount);     // total_discount
                psMain.setBigDecimal(i++, qt.totalVatValue);     // total_vat_value
                psMain.setBigDecimal(i++, qt.totalAfterVat);     // total_after_vat
                psMain.setBigDecimal(i++, qt.totalExceptVat);    // total_except_vat
                psMain.setBigDecimal(i++, qt.totalAmount);       // total_amount
                psMain.setBigDecimal(i++, qt.totalBeforeVat);    // total_before_vat

                psMain.setString(i++, remark);                   // remark (เหตุผลยกเลิก)
                psMain.setString(i++, docTime);                  // doc_time
                psMain.setString(i++, "SOC");                    // doc_format_code
                psMain.setString(i++, custCode);                 // creator_code

                psMain.executeUpdate();
            }

            // 6) Copy detail จาก QT -> SOC ด้วย INSERT...SELECT
            //    สำคัญ: คัดลอก set_ref_line/ref_guid/item_type/item_code_main/price_set_ratio เพื่อรองรับ set/sub_item
            //    ไม่คัดลอก roworder (เป็น PK) ให้ DB gen ใหม่
            String sqlCopyDetail
                    = "insert into ic_trans_detail ("
                    + "  trans_type, trans_flag, doc_date, doc_no, doc_ref, cust_code, inquiry_type, "
                    + "  item_code, item_name, unit_code, qty, price, discount, sum_amount, remark, line_number, "
                    + "  branch_code, wh_code, shelf_code, stand_value, divide_value, ratio, vat_type, "
                    + "  set_ref_line, set_ref_price, set_ref_qty, item_type, item_code_main, ref_guid, "
                    + "  doc_time, doc_date_calc, discount_amount, price_set_ratio, sale_code "
                    + ") "
                    + "select "
                    + "  trans_type, ? as trans_flag, ? as doc_date, ? as doc_no, '' as doc_ref, cust_code, inquiry_type, "
                    + "  item_code, item_name, unit_code, qty, price, discount, sum_amount, remark, line_number, "
                    + "  branch_code, wh_code, shelf_code, stand_value, divide_value, ratio, vat_type, "
                    + "  set_ref_line, set_ref_price, set_ref_qty, item_type, item_code_main, ref_guid, "
                    + "  ? as doc_time, ? as doc_date_calc, discount_amount, price_set_ratio, sale_code "
                    + "from ic_trans_detail "
                    + "where doc_no = ? "
                    + "order by line_number";

            try (PreparedStatement psCopy = conn.prepareStatement(sqlCopyDetail)) {
                int i = 1;
                psCopy.setInt(i++, 31);                           // new trans_flag
                psCopy.setDate(i++, java.sql.Date.valueOf(cancelDocDate)); // new doc_date
                psCopy.setString(i++, docNoSOC);                  // new doc_no
                psCopy.setString(i++, docTime);                   // new doc_time
                psCopy.setDate(i++, java.sql.Date.valueOf(cancelDocDate)); // new doc_date_calc
                psCopy.setString(i++, docRefQT);                  // source doc_no (QT)

                psCopy.executeUpdate();
            }

            // 7) Update QT last_status=1
            try (PreparedStatement psUpd = conn.prepareStatement(
                    "update ic_trans set last_status = 1 where doc_no = ? and trans_flag = 30"
            )) {
                psUpd.setString(1, docRefQT);
                psUpd.executeUpdate();
            }

            conn.commit();

            res.put("success", true);
            res.put("msg", "success");
            res.put("cancel_doc_no", docNoSOC);
            res.put("ref_doc_no", docRefQT);

            return Response.ok(res.toString(), MediaType.APPLICATION_JSON).build();

        } catch (Exception e) {
            try {
                if (conn != null) {
                    conn.rollback();
                }
            } catch (Exception ignore) {
            }
            return Response.status(400).entity("{ERROR: " + e.getMessage() + "}").build();
        } finally {
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (Exception ignore) {
            }
        }
    }

    // -------------------- helpers --------------------
    private boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }

    private int parseIntSafe(String s, int def) {
        try {
            return Integer.parseInt(s);
        } catch (Exception e) {
            return def;
        }
    }

    private interface Binder {

        void bind(PreparedStatement ps) throws Exception;
    }

    private boolean exists(Connection conn, String sql, Binder binder) throws Exception {
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            binder.bind(ps);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    private static class QtHeader {

        LocalDate docDate;

        int inquiryType;
        int vatType;

        String branchCode;
        String saleCode;

        int sendType;
        int sendDay;
        LocalDate sendDate;

        int creditDay;
        LocalDate creditDate;

        java.math.BigDecimal vatRate;
        java.math.BigDecimal totalValue;
        java.math.BigDecimal totalDiscount;
        java.math.BigDecimal totalVatValue;
        java.math.BigDecimal totalAfterVat;
        java.math.BigDecimal totalExceptVat;
        java.math.BigDecimal totalAmount;
        java.math.BigDecimal totalBeforeVat;

        int lastStatus;
    }

    private QtHeader loadQtHeader(Connection conn, String docRefQT, String custCode) throws Exception {

        // PK ของ ic_trans คือ (doc_no, trans_flag) ดังนั้นเลือก QT ด้วย trans_flag=30
        String sql
                = "select "
                + "  doc_date, inquiry_type, vat_type, "
                + "  coalesce(branch_code,'') as branch_code, "
                + "  coalesce(sale_code,'') as sale_code, "
                + "  coalesce(send_type,0) as send_type, "
                + "  coalesce(send_day,0) as send_day, "
                + "  coalesce(send_date, doc_date) as send_date, "
                + "  coalesce(credit_day,0) as credit_day, "
                + "  coalesce(credit_date, doc_date) as credit_date, "
                + "  coalesce(vat_rate,0) as vat_rate, "
                + "  coalesce(total_value,0) as total_value, "
                + "  coalesce(total_discount,0) as total_discount, "
                + "  coalesce(total_vat_value,0) as total_vat_value, "
                + "  coalesce(total_after_vat,0) as total_after_vat, "
                + "  coalesce(total_except_vat,0) as total_except_vat, "
                + "  coalesce(total_amount,0) as total_amount, "
                + "  coalesce(total_before_vat,0) as total_before_vat, "
                + "  coalesce(last_status,0) as last_status "
                + "from ic_trans "
                + "where doc_no = ? and trans_flag = 30 and doc_format_code = 'QT' and cust_code = ? "
                + "limit 1";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, docRefQT);
            ps.setString(2, custCode);

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }

                QtHeader h = new QtHeader();
                h.docDate = rs.getDate("doc_date").toLocalDate();

                h.inquiryType = rs.getInt("inquiry_type");
                h.vatType = rs.getInt("vat_type");

                h.branchCode = rs.getString("branch_code");
                h.saleCode = rs.getString("sale_code");

                h.sendType = rs.getInt("send_type");
                h.sendDay = rs.getInt("send_day");
                h.sendDate = rs.getDate("send_date").toLocalDate();

                h.creditDay = rs.getInt("credit_day");
                h.creditDate = rs.getDate("credit_date").toLocalDate();

                h.vatRate = rs.getBigDecimal("vat_rate");
                h.totalValue = rs.getBigDecimal("total_value");
                h.totalDiscount = rs.getBigDecimal("total_discount");
                h.totalVatValue = rs.getBigDecimal("total_vat_value");
                h.totalAfterVat = rs.getBigDecimal("total_after_vat");
                h.totalExceptVat = rs.getBigDecimal("total_except_vat");
                h.totalAmount = rs.getBigDecimal("total_amount");
                h.totalBeforeVat = rs.getBigDecimal("total_before_vat");

                h.lastStatus = rs.getInt("last_status");

                return h;
            }
        }
    }

    @GET
    @Path("/loginemp")
    public Response login(
            @QueryParam("user_code") String strUserCode,
            @QueryParam("password") String strPassword) {
        JSONObject __objResponse = new JSONObject();
        __objResponse.put("success", false);
        try {
            _routine __routine = new _routine();
            Connection __conn = __routine._connect("wawa2", _global.FILE_CONFIG("DATA"));
            String __strQUERY1 = "SELECT code as user_code, name_1 as user_name FROM erp_user WHERE upper(code)=upper('" + strUserCode + "') AND password='" + strPassword + "' ORDER BY code";

            Statement __stmt1;
            ResultSet __rs1;
            __stmt1 = __conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            __rs1 = __stmt1.executeQuery(__strQUERY1);
            JSONArray __jsonArr = new JSONArray();
            while (__rs1.next()) {

                JSONObject obj = new JSONObject();
                obj.put("user_code", __rs1.getString("user_code"));
                obj.put("user_name", __rs1.getString("user_name"));

                __jsonArr.put(obj);

            }
            __rs1.close();
            __stmt1.close();
            __conn.close();
            __objResponse.put("success", true);
            __objResponse.put("data", __jsonArr);
        } catch (Exception ex) {
            return Response.status(400).entity("{ERROR: " + ex.getMessage() + "}").build();
        }
        return Response.ok(String.valueOf(__objResponse), MediaType.APPLICATION_JSON).build();
    }

    @GET
    @Path("/logincus")
    public Response logincus(
            @QueryParam("user_code") String strUserCode,
            @QueryParam("password") String strPassword) {
        String strProvider = "DATA";
        String strDatabaseName = "wawa2";
        JSONObject __objResponse = new JSONObject();
        __objResponse.put("success", false);
        try {
            _routine __routine = new _routine();
            Connection __conn = __routine._connect(strDatabaseName, _global.FILE_CONFIG(strProvider));
            String __strQUERY1 = "SELECT code as user_code,name_1 as user_name,address,telephone,coalesce((select tax_id from ar_customer_detail where ar_code = code),'') as tax_id FROM ar_customer WHERE upper(code)=upper('" + strUserCode + "') AND country='" + strPassword + "' ORDER BY code";

            Statement __stmt1;
            ResultSet __rs1;
            __stmt1 = __conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            __rs1 = __stmt1.executeQuery(__strQUERY1);

            JSONArray __jsonArr = new JSONArray();
            while (__rs1.next()) {

                JSONObject obj = new JSONObject();
                obj.put("user_code", __rs1.getString("user_code"));
                obj.put("user_name", __rs1.getString("user_name"));
                obj.put("address", __rs1.getString("address"));
                obj.put("telephone", __rs1.getString("telephone"));
                obj.put("tax_id", __rs1.getString("tax_id"));

                __jsonArr.put(obj);

            }
            __rs1.close();
            __stmt1.close();
            __conn.close();
            __objResponse.put("success", true);
            __objResponse.put("data", __jsonArr);
        } catch (Exception ex) {
            return Response.status(400).entity("{ERROR: " + ex.getMessage() + "}").build();
        }
        return Response.ok(String.valueOf(__objResponse), MediaType.APPLICATION_JSON).build();
    }

    @GET
    @Path("/setfav")
    public Response setFav(
            @QueryParam("status") String status,
            @QueryParam("cust_code") String strCust,
            @QueryParam("item_code") String strItem) {
        String strProvider = "DATA";
        String strDatabaseName = "wawa2";
        JSONObject __objResponse = new JSONObject();
        __objResponse.put("success", false);
        try {
            _routine __routine = new _routine();
            Connection __conn = __routine._connect(strDatabaseName, _global.FILE_CONFIG(strProvider));

            Statement __stmtdelete = __conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            __stmtdelete.executeUpdate("delete from ar_item_by_customer where ar_code = '" + strCust + "' and ic_code = '" + strItem + "' ;");
            __stmtdelete.close();

            String __strQUERY1 = "insert into ar_item_by_customer (status,ic_code,ar_code) values('" + status + "','" + strItem + "','" + strCust + "')";

            Statement __stmtMain;
            __stmtMain = __conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            __stmtMain.executeUpdate(__strQUERY1);
            __stmtMain.close();

            __objResponse.put("success", true);
            __conn.close();
        } catch (Exception ex) {
            return Response.status(400).entity("{ERROR: " + ex.getMessage() + "}").build();
        }
        return Response.ok(String.valueOf(__objResponse), MediaType.APPLICATION_JSON).build();
    }

    @GET
    @Path("/getAdvancePayment")
    public Response getAdvancePayment(
            @QueryParam("cust_code") String strCust
    ) {
        String strProvider = "DATA";
        String strDatabaseName = "wawa2";
        JSONObject __objResponse = new JSONObject();
        __objResponse.put("success", false);
        try {
            _routine __routine = new _routine();
            Connection __conn = __routine._connect(strDatabaseName, _global.FILE_CONFIG(strProvider));
            String _where = "";

            String __strQUERY1 = "select cust_code as cust_code,cust_name as cust_name,\n"
                    + "case when _def_last_status = 1 then 0 else deposit_buy2 end as deposit_buy2,\n"
                    + "case when _def_last_status = 1 then 0 else sum_used end as sum_used,\n"
                    + "case when _def_last_status = 1 then 0 else total_amount-(deposit_buy2+sum_used) end as balance_amount,\n"
                    + "doc_date as doc_date,doc_no as doc_no,doc_ref_date as doc_ref_date,\n"
                    + "doc_ref as doc_ref,total_amount as total_amount,vat_type as vat_type,\n"
                    + "vat_rate as vat_rate,last_status as last_status \n"
                    + "from (select cust_code,\n"
                    + "(select name_1 from ar_customer where ic_trans.cust_code=ar_customer.code) as cust_name,\n"
                    + "coalesce((select sum(total_amount) from ic_trans as x1 where x1.last_status=0 and x1.doc_ref=ic_trans.doc_no and x1.trans_flag in (112,42)),0) as deposit_buy2,\n"
                    + "coalesce((select sum(amount) from cb_trans_detail as x2 where x2.last_status=0 and x2.trans_number=ic_trans.doc_no and x2.trans_flag not in (40,110)),0) as sum_used,\n"
                    + "doc_date,doc_no,doc_time,cashier_code,doc_ref_date,doc_ref,total_amount,total_before_vat,vat_type,\n"
                    + "vat_rate,last_status as _def_last_status,\n"
                    + "cast(last_status as varchar)||','||cast(used_status as varchar)||','||cast(doc_success as varchar)||','||cast(not_approve_1 as varchar)||','||cast(on_hold as varchar)||','||cast(approve_status as varchar)||','||cast(expire_status  as varchar)||','||cast(used_status_2  as varchar) as last_status \n"
                    + "from ic_trans  \n"
                    + "where trans_flag in (40,9040)  \n"
                    + "and is_doc_copy <> 1 \n"
                    + "and cust_code = '" + strCust + "') as temp1 \n"
                    + "order by doc_date desc,doc_no limit 20";

            Statement __stmt1;
            ResultSet __rs1;

            System.out.println(__strQUERY1);
            __stmt1 = __conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            __rs1 = __stmt1.executeQuery(__strQUERY1);

            JSONArray __jsonArr = new JSONArray();
            while (__rs1.next()) {

                JSONObject obj = new JSONObject();
                obj.put("doc_no", __rs1.getString("doc_no"));
                obj.put("doc_date", __rs1.getString("doc_date"));
                obj.put("total_amount", __rs1.getString("total_amount"));
                obj.put("used", __rs1.getString("sum_used"));
                obj.put("balance_amount", __rs1.getString("balance_amount"));

                __jsonArr.put(obj);

            }
            __rs1.close();
            __conn.close();
            __objResponse.put("data", __jsonArr);
            __objResponse.put("success", true);

        } catch (Exception ex) {
            return Response.status(400).entity("{ERROR: " + ex.getMessage() + "}").build();
        }
        return Response.ok(String.valueOf(__objResponse), MediaType.APPLICATION_JSON).build();
    }

    @GET
    @Path("/getOrderHistory")
    public Response getOrderHistory(
            @QueryParam("cust_code") String strCust,
            @QueryParam("status") String strStatus
    ) {
        String strProvider = "DATA";
        String strDatabaseName = "wawa2";
        JSONObject __objResponse = new JSONObject();
        __objResponse.put("success", false);
        try {
            _routine __routine = new _routine();
            Connection __conn = __routine._connect(strDatabaseName, _global.FILE_CONFIG(strProvider));
            String _where = "";
            if (!strStatus.equals("")) {
                if (!strStatus.equals("partial")) {
                    _where += " and status = '" + strStatus + "' ";
                }
            }

//            String __strQUERY1 = "select * from (select COALESCE(ic_inv.remark_5,'') as remark_5,COALESCE(ap_inv.doc_no,'') as inv_doc_no,COALESCE(ap_ar_cb.wallet_amount,0) as wallet_amount,COALESCE(ic_qt.remark,'') as remark_qt,COALESCE(ic_soc.remark,'') as remark_cancel,COALESCE(ap_inv.remark,'') as remark_inv,ic_qt.doc_no,ic_qt.doc_date,ic_qt.doc_time,ic_qt.cust_code,ic_qt.send_type,ic_qt.sale_code as emp_code,coalesce((select name_1 from erp_user where upper(code) = upper(ic_qt.sale_code) limit 1),'') as emp_name,ic_qt.total_amount,ic_qt.total_except_vat,ic_qt.total_after_vat,ic_qt.total_vat_value,\n"
//                    + "COALESCE((select \n"
//                    + "                     balance_amount \n"
//                    + "                    from (select cust_code, doc_date , credit_date as due_date , doc_no , \n"
//                    + "                    trans_flag as doc_type , used_status , doc_ref as ref_doc_no , doc_ref_date as ref_doc_date , coalesce(total_amount,0) as amount , \n"
//                    + "                    coalesce(total_amount,0)-(select coalesce(sum(coalesce(sum_pay_money,0)),0) from ap_ar_trans_detail \n"
//                    + "                    where coalesce(last_status, 0)=0 and trans_flag in (239) and ic_trans.doc_no=ap_ar_trans_detail.billing_no \n"
//                    + "                    and ic_trans.doc_date=ap_ar_trans_detail.billing_date) as balance_amount,branch_code  \n"
//                    + "                    from ic_trans  where  coalesce(last_status, 0)=0  and trans_flag=44 and (inquiry_type=0  or inquiry_type=2) and cust_code= ic_qt.cust_code \n"
//                    + "                    \n"
//                    + "                    union all select cust_code , doc_date , credit_date as due_date , \n"
//                    + "                    doc_no , trans_flag as doc_type , used_status , '' as ref_doc_no , \n"
//                    + "                    null as ref_doc_date , coalesce(total_amount,0) as amount , coalesce(total_amount,0)-(select coalesce(sum(coalesce(sum_pay_money,0)),0) \n"
//                    + "                    from ap_ar_trans_detail where coalesce(last_status, 0)=0 and trans_flag in (239) and ic_trans.doc_no=ap_ar_trans_detail.billing_no \n"
//                    + "                    and ic_trans.doc_date=ap_ar_trans_detail.billing_date ) as balance_amount,branch_code  from ic_trans  where  coalesce(last_status, 0)=0   \n"
//                    + "                    and (trans_flag=46 or trans_flag=93 or trans_flag=99 or trans_flag=95 or trans_flag=101)  and cust_code=ic_qt.cust_code \n"
//                    + "                    \n"
//                    + "                    union all select cust_code , doc_date , credit_date as due_date , doc_no , trans_flag as doc_type , used_status , '' as ref_doc_no , \n"
//                    + "                    null as ref_doc_date , -1*coalesce(total_amount,0) as amount , -1*(coalesce(total_amount,0)+(select coalesce(sum(coalesce(sum_pay_money,0)),0) \n"
//                    + "                    from ap_ar_trans_detail where coalesce(last_status, 0)=0 and trans_flag in (239) and ic_trans.doc_no=ap_ar_trans_detail.billing_no \n"
//                    + "                    and ic_trans.doc_date=ap_ar_trans_detail.billing_date)) as balance_amount,branch_code from ic_trans  where  coalesce(last_status, 0)=0 \n"
//                    + "                    and ((trans_flag=48 and inquiry_type in (0,2,4) ) or trans_flag=97 or trans_flag=103)  and cust_code=ic_qt.cust_code ) as xx \n"
//                    + "                    where balance_amount  <> 0 and doc_no = ap_ar.billing_no order by cust_code, doc_date, doc_no limit 1 ),0) as balance,\n"
//                    + "                    case when ap_ar.doc_no is not null THEN 'success' when ap_ar.doc_no is null and ap_inv.doc_no is not null THEN 'payment' when  ap_ar.doc_no is null and ap_inv.doc_no is null and ap_so.doc_no is not null THEN 'packing' when ic_soc.doc_no is not null THEN 'cancel' else 'pending' end as status\n"
//                    + "from ic_trans ic_qt left join \n"
//                    + "ic_trans ic_soc on ic_soc.doc_ref = ic_qt.doc_no and ic_soc.trans_flag = 31 left join \n"
//                    + "ap_ar_trans_detail ap_so on ap_so.billing_no = ic_qt.doc_no and ap_so.trans_flag = 36 left join \n"
//                    + "ap_ar_trans_detail ap_inv on ap_inv.billing_no = ap_so.doc_no and ap_inv.trans_flag = 44  left join \n"
//                    + "ic_trans ic_inv on ic_inv.doc_no = ap_inv.doc_no and ic_inv.trans_flag = 44  left join \n"
//                    + "ap_ar_trans_detail ap_ar on ap_ar.billing_no = ap_inv.doc_no and ap_ar.trans_flag = 239  left join \n"
//                    + "cb_trans ap_ar_cb on ap_ar_cb.doc_no = ap_ar.doc_no and ap_ar_cb.trans_flag = 239  "
//                    + " where ic_qt.trans_flag = 30  and ic_qt.cust_code = '" + strCust + "' and ic_qt.doc_no like '%MQT%' order by doc_date desc  ) as temp where 1=1 " + _where + " order by doc_date desc  limit 40 ";
            String __strQUERY1 = "WITH SUM_CN AS (\n"
                    + "select b.ref_doc_no as ref_doc_no,\n"
                    + "sum(a.total_amount) as cn_total_amount,\n"
                    + "sum(a.total_except_vat) as cn_total_except_vat,\n"
                    + "sum(a.total_after_vat) as cn_total_after_vat,\n"
                    + "sum(a.total_vat_value) as cn_total_vat_value\n"
                    + "from ic_trans a\n"
                    + "left join ic_trans_detail b on a.doc_no=b.doc_no\n"
                    + "\n"
                    + "group by b.ref_doc_no\n"
                    + ")\n"
                    + "\n"
                    + "SELECT DISTINCT *\n"
                    + "FROM (\n"
                    + "    SELECT\n"
                    + "        COALESCE(ic_inv.remark_5, '') AS remark_5,\n"
                    + "        COALESCE(ap_inv.doc_no, '') AS inv_doc_no,\n"
                    + "        COALESCE(ap_inv.doc_date::text, '') AS inv_doc_date,\n"
                    + "        COALESCE(ap_ar_cb.wallet_amount, 0) AS wallet_amount,\n"
                    + "        COALESCE(ic_qt.remark, '') AS remark_qt,\n"
                    + "        COALESCE(ic_soc.remark, '') AS remark_cancel,\n"
                    + "        COALESCE(ap_inv.remark, '') AS remark_inv,\n"
                    + "\n"
                    + "        ic_qt.doc_no,\n"
                    + "        ic_qt.doc_date,\n"
                    + "        ic_qt.doc_time,\n"
                    + "        ic_qt.cust_code,\n"
                    + "        ic_qt.send_type,\n"
                    + "        ic_qt.sale_code AS emp_code,\n"
                    + "\n"
                    + "        COALESCE((\n"
                    + "            SELECT name_1\n"
                    + "            FROM erp_user\n"
                    + "            WHERE UPPER(code) = UPPER(ic_qt.sale_code)\n"
                    + "            LIMIT 1\n"
                    + "        ), '') AS emp_name,\n"
                    + "\n"
                    + "        ic_qt.total_amount-coalesce((select cn_total_amount from SUM_CN where ic_inv.doc_no=SUM_CN.ref_doc_no),0) as total_amount,"
                    + "        coalesce((select cn_total_amount from SUM_CN where ic_inv.doc_no=SUM_CN.ref_doc_no),0) as cn_total_amount,"
                    + "        ic_qt.total_except_vat-coalesce((select cn_total_except_vat from SUM_CN where ic_inv.doc_no=SUM_CN.ref_doc_no),0) as total_except_vat,\n"
                    + "        ic_qt.total_after_vat-coalesce((select cn_total_after_vat from SUM_CN where ic_inv.doc_no=SUM_CN.ref_doc_no),0) as total_after_vat,\n"
                    + "        ic_qt.total_vat_value-coalesce((select cn_total_vat_value from SUM_CN where ic_inv.doc_no=SUM_CN.ref_doc_no),0) as total_vat_value,\n"
                    + "\n"
                    + "        COALESCE((\n"
                    + "            SELECT balance_amount\n"
                    + "            FROM (\n"
                    + "                SELECT\n"
                    + "                    cust_code, doc_date, credit_date AS due_date, doc_no,\n"
                    + "                    trans_flag AS doc_type, used_status, doc_ref AS ref_doc_no,\n"
                    + "                    doc_ref_date AS ref_doc_date,\n"
                    + "                    COALESCE(total_amount, 0) AS amount,\n"
                    + "                    COALESCE(total_amount, 0) - (\n"
                    + "                        SELECT COALESCE(SUM(COALESCE(sum_pay_money, 0)), 0)\n"
                    + "                        FROM ap_ar_trans_detail\n"
                    + "                        WHERE COALESCE(last_status, 0) = 0\n"
                    + "                            AND trans_flag IN (239)\n"
                    + "                            AND ic_trans.doc_no = ap_ar_trans_detail.billing_no\n"
                    + "                            AND ic_trans.doc_date = ap_ar_trans_detail.billing_date\n"
                    + "                    ) AS balance_amount,\n"
                    + "                    branch_code\n"
                    + "                FROM ic_trans\n"
                    + "                WHERE COALESCE(last_status, 0) = 0\n"
                    + "                    AND trans_flag = 44\n"
                    + "                    AND inquiry_type IN (0, 2)\n"
                    + "                    AND cust_code = ic_qt.cust_code\n"
                    + "\n"
                    + "                UNION ALL\n"
                    + "\n"
                    + "                SELECT\n"
                    + "                    cust_code, doc_date, credit_date AS due_date, doc_no,\n"
                    + "                    trans_flag AS doc_type, used_status, '' AS ref_doc_no,\n"
                    + "                    NULL AS ref_doc_date,\n"
                    + "                    COALESCE(total_amount, 0) AS amount,\n"
                    + "                    COALESCE(total_amount, 0) - (\n"
                    + "                        SELECT COALESCE(SUM(COALESCE(sum_pay_money, 0)), 0)\n"
                    + "                        FROM ap_ar_trans_detail\n"
                    + "                        WHERE COALESCE(last_status, 0) = 0\n"
                    + "                            AND trans_flag IN (239)\n"
                    + "                            AND ic_trans.doc_no = ap_ar_trans_detail.billing_no\n"
                    + "                            AND ic_trans.doc_date = ap_ar_trans_detail.billing_date\n"
                    + "                    ) AS balance_amount,\n"
                    + "                    branch_code\n"
                    + "                FROM ic_trans\n"
                    + "                WHERE COALESCE(last_status, 0) = 0\n"
                    + "                    AND trans_flag IN (46, 93, 95, 99, 101)\n"
                    + "                    AND cust_code = ic_qt.cust_code\n"
                    + "\n"
                    + "                UNION ALL\n"
                    + "\n"
                    + "                SELECT\n"
                    + "                    cust_code, doc_date, credit_date AS due_date, doc_no,\n"
                    + "                    trans_flag AS doc_type, used_status, '' AS ref_doc_no,\n"
                    + "                    NULL AS ref_doc_date,\n"
                    + "                    -1 * COALESCE(total_amount, 0) AS amount,\n"
                    + "                    -1 * (COALESCE(total_amount, 0) + (\n"
                    + "                            SELECT COALESCE(SUM(COALESCE(sum_pay_money, 0)), 0)\n"
                    + "                            FROM ap_ar_trans_detail\n"
                    + "                            WHERE COALESCE(last_status, 0) = 0\n"
                    + "                                AND trans_flag IN (239)\n"
                    + "                                AND ic_trans.doc_no = ap_ar_trans_detail.billing_no\n"
                    + "                                AND ic_trans.doc_date = ap_ar_trans_detail.billing_date\n"
                    + "                        )\n"
                    + "                    ) AS balance_amount,\n"
                    + "                    branch_code\n"
                    + "                FROM ic_trans\n"
                    + "                WHERE COALESCE(last_status, 0) = 0\n"
                    + "                    AND (\n"
                    + "                        (trans_flag = 48 AND inquiry_type IN (0, 2, 4))\n"
                    + "                        OR trans_flag IN (97, 103)\n"
                    + "                    )\n"
                    + "                    AND cust_code = ic_qt.cust_code\n"
                    + "            ) AS xx\n"
                    + "            WHERE balance_amount <> 0\n"
                    + "              AND doc_no = ap_ar.billing_no\n"
                    + "            ORDER BY cust_code, doc_date, doc_no\n"
                    + "            LIMIT 1\n"
                    + "        ), 0) AS balance,\n"
                    + "\n"
                    + "        CASE\n"
                    + "            WHEN ic_soc.doc_no IS NOT NULL OR ic_ssc.doc_no IS NOT NULL THEN 'cancel'\n"
                    + "            WHEN ap_ar.doc_no IS NOT NULL or cb_inv.total_amount_pay > 0 THEN 'success'\n"
                    + "            WHEN ap_ar.doc_no IS NULL AND ap_inv.doc_no IS NOT NULL THEN 'payment'\n"
                    + "            WHEN ap_ar.doc_no IS NULL AND ap_inv.doc_no IS NULL AND ap_so.doc_no IS NOT NULL THEN 'packing'\n"
                    + "            ELSE 'pending'\n"
                    + "        END AS status\n"
                    + "\n"
                    + "    FROM ic_trans ic_qt\n"
                    + "    LEFT JOIN ic_trans ic_soc ON ic_soc.doc_ref = ic_qt.doc_no AND ic_soc.trans_flag = 31\n"
                    + "    LEFT JOIN ap_ar_trans_detail ap_so ON ap_so.billing_no = ic_qt.doc_no AND ap_so.trans_flag = 36\n"
                    + "    LEFT JOIN ic_trans ic_ssc ON ic_ssc.doc_ref = ap_so.doc_no AND ic_ssc.trans_flag = 37\n"
                    + "    LEFT JOIN ap_ar_trans_detail ap_inv ON ap_inv.billing_no = ap_so.doc_no AND ap_inv.trans_flag = 44 "
                    + "    LEFT JOIN ic_trans ic_inv ON ic_inv.doc_no = ap_inv.doc_no AND ic_inv.trans_flag = 44\n"
                    + "    LEFT JOIN cb_trans cb_inv ON cb_inv.doc_no = ap_inv.doc_no AND ic_inv.trans_flag = 44 "
                    + "    LEFT JOIN ap_ar_trans_detail ap_ar ON ap_ar.billing_no = ap_inv.doc_no AND ap_ar.trans_flag = 239\n"
                    + "    LEFT JOIN cb_trans ap_ar_cb ON ap_ar_cb.doc_no = ap_ar.doc_no AND ap_ar_cb.trans_flag = 239\n"
                    + " "
                    + "    WHERE\n"
                    + "        ic_qt.trans_flag = 30\n"
                    + "        AND ic_qt.cust_code = '" + strCust + "' \n"
                    + "        AND ic_qt.doc_no LIKE '%MQT%'\n"
                    + "    ORDER BY doc_date DESC\n"
                    + ") AS temp  WHERE 1 = 1 " + _where + " ORDER BY doc_date DESC,doc_time DESC\n"
                    + " LIMIT 40;";

            Statement __stmt1;
            ResultSet __rs1;
//            success=สำเร็จ
//            partial=ชำระแล้วบางส่วน
//            payment=กำลังจัดส่ง / รอรับชำระ
//            packing=กำลังจัดสินค้า
//            cancel=ยกเลิก
//            pending=รอตรวจสอบ
            //   System.out.println(__strQUERY1);
            __stmt1 = __conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            __rs1 = __stmt1.executeQuery(__strQUERY1);

            JSONArray __jsonArr = new JSONArray();
            while (__rs1.next()) {
                if (strStatus.equals("partial")) {
                    if (__rs1.getString("status").equals("success") && Float.parseFloat(__rs1.getString("balance")) > 0) {
                        JSONObject obj = new JSONObject();

                        obj.put("doc_no", __rs1.getString("doc_no"));
                        obj.put("doc_date", __rs1.getString("doc_date"));
                        obj.put("doc_time", __rs1.getString("doc_time"));
                        obj.put("cust_code", __rs1.getString("cust_code"));
                        obj.put("send_type", __rs1.getString("send_type"));
                        obj.put("total_amount", __rs1.getString("total_amount"));
                        obj.put("emp_code", __rs1.getString("emp_code"));
                        obj.put("emp_name", __rs1.getString("emp_name"));
                        obj.put("balance", __rs1.getString("balance"));
                        obj.put("remark_qt", __rs1.getString("remark_qt"));
                        obj.put("remark_cancel", __rs1.getString("remark_cancel"));
                        obj.put("remark_inv", __rs1.getString("remark_inv"));
                        obj.put("remark_5", __rs1.getString("remark_5"));
                        obj.put("inv_doc_no", __rs1.getString("inv_doc_no"));
                        obj.put("inv_doc_date", __rs1.getString("inv_doc_date"));
                        obj.put("wallet_amount", __rs1.getString("wallet_amount"));
                        obj.put("total_except_vat", __rs1.getString("total_except_vat"));
                        obj.put("total_after_vat", __rs1.getString("total_after_vat"));
                        obj.put("total_vat_value", __rs1.getString("total_vat_value"));
                        obj.put("cn_total_amount", __rs1.getString("cn_total_amount"));

                        if (__rs1.getString("status").equals("success") && Float.parseFloat(__rs1.getString("balance")) > 0) {
                            obj.put("status", "partial");
                        } else {
                            obj.put("status", __rs1.getString("status"));
                        }

                        __jsonArr.put(obj);
                    }
                } else if (strStatus.equals("success")) {
                    if (__rs1.getString("status").equals("success") && Float.parseFloat(__rs1.getString("balance")) == 0) {
                        JSONObject obj = new JSONObject();
                        obj.put("doc_no", __rs1.getString("doc_no"));
                        obj.put("doc_date", __rs1.getString("doc_date"));
                        obj.put("doc_time", __rs1.getString("doc_time"));
                        obj.put("cust_code", __rs1.getString("cust_code"));
                        obj.put("send_type", __rs1.getString("send_type"));
                        obj.put("total_amount", __rs1.getString("total_amount"));
                        obj.put("emp_code", __rs1.getString("emp_code"));
                        obj.put("emp_name", __rs1.getString("emp_name"));
                        obj.put("balance", __rs1.getString("balance"));
                        obj.put("remark_qt", __rs1.getString("remark_qt"));
                        obj.put("remark_cancel", __rs1.getString("remark_cancel"));
                        obj.put("remark_inv", __rs1.getString("remark_inv"));
                        obj.put("remark_5", __rs1.getString("remark_5"));
                        obj.put("inv_doc_no", __rs1.getString("inv_doc_no"));
                        obj.put("inv_doc_date", __rs1.getString("inv_doc_date"));
                        obj.put("wallet_amount", __rs1.getString("wallet_amount"));
                        obj.put("total_except_vat", __rs1.getString("total_except_vat"));
                        obj.put("total_after_vat", __rs1.getString("total_after_vat"));
                        obj.put("total_vat_value", __rs1.getString("total_vat_value"));
                        obj.put("cn_total_amount", __rs1.getString("cn_total_amount"));
                        if (__rs1.getString("status").equals("success") && Float.parseFloat(__rs1.getString("balance")) > 0) {
                            obj.put("status", "partial");
                        } else {
                            obj.put("status", __rs1.getString("status"));
                        }

                        __jsonArr.put(obj);
                    }
                } else {

                    JSONObject obj = new JSONObject();
                    obj.put("doc_no", __rs1.getString("doc_no"));
                    obj.put("doc_date", __rs1.getString("doc_date"));
                    obj.put("doc_time", __rs1.getString("doc_time"));
                    obj.put("cust_code", __rs1.getString("cust_code"));
                    obj.put("send_type", __rs1.getString("send_type"));
                    obj.put("total_amount", __rs1.getString("total_amount"));
                    obj.put("emp_code", __rs1.getString("emp_code"));
                    obj.put("emp_name", __rs1.getString("emp_name"));
                    obj.put("balance", __rs1.getString("balance"));
                    obj.put("remark_qt", __rs1.getString("remark_qt"));
                    obj.put("remark_cancel", __rs1.getString("remark_cancel"));
                    obj.put("remark_inv", __rs1.getString("remark_inv"));
                    obj.put("remark_5", __rs1.getString("remark_5"));
                    obj.put("inv_doc_no", __rs1.getString("inv_doc_no"));
                    obj.put("inv_doc_date", __rs1.getString("inv_doc_date"));
                    obj.put("wallet_amount", __rs1.getString("wallet_amount"));
                    obj.put("total_except_vat", __rs1.getString("total_except_vat"));
                    obj.put("total_after_vat", __rs1.getString("total_after_vat"));
                    obj.put("total_vat_value", __rs1.getString("total_vat_value"));
                    obj.put("cn_total_amount", __rs1.getString("cn_total_amount"));
                    if (__rs1.getString("status").equals("success") && Float.parseFloat(__rs1.getString("balance")) > 0) {
                        obj.put("status", "partial");
                    } else {
                        obj.put("status", __rs1.getString("status"));
                    }

                    __jsonArr.put(obj);
                }
            }
            __rs1.close();
            __conn.close();
            __objResponse.put("data", __jsonArr);
            __objResponse.put("success", true);

        } catch (Exception ex) {
            return Response.status(400).entity("{ERROR: " + ex.getMessage() + "}").build();
        }
        return Response.ok(String.valueOf(__objResponse), MediaType.APPLICATION_JSON).build();
    }

//    @GET
//    @Path("/getOrderDetail")
//    public Response getOrderDetail(
//            @QueryParam("cust_code") String strCust,
//            @QueryParam("doc_no") String strDocNo
//    ) {
//        String strProvider = "DATA";
//        String strDatabaseName = "wawa2";
//        JSONObject __objResponse = new JSONObject();
//        __objResponse.put("success", false);
//        try {
//            _routine __routine = new _routine();
//            Connection __conn = __routine._connect(strDatabaseName, _global.FILE_CONFIG(strProvider));
//
//            String __strQUERY1 = "select * from (select COALESCE(ic_inv.remark_5,'') as remark_5,COALESCE(its.transport_name,'') as address ,COALESCE(its.transport_telephone,'')as telephone ,COALESCE(its.transport_address,'') as address_name,ic_qt.doc_no,ic_qt.doc_date,ic_qt.doc_time,ic_qt.cust_code,ic_qt.send_type,ic_qt.send_date,ic_qt.send_day,ic_qt.sale_code as emp_code,coalesce((select name_1 from erp_user where upper(code) = upper(ic_qt.sale_code) limit 1),'') as emp_name,ic_qt.total_amount,ic_qt.total_except_vat,ic_qt.total_after_vat,ic_qt.total_vat_value,\n"
//                    + "COALESCE((select \n"
//                    + "                     balance_amount \n"
//                    + "                    from (select cust_code, doc_date , credit_date as due_date , doc_no , \n"
//                    + "                    trans_flag as doc_type , used_status , doc_ref as ref_doc_no , doc_ref_date as ref_doc_date , coalesce(total_amount,0) as amount , \n"
//                    + "                    coalesce(total_amount,0)-(select coalesce(sum(coalesce(sum_pay_money,0)),0) from ap_ar_trans_detail \n"
//                    + "                    where coalesce(last_status, 0)=0 and trans_flag in (239) and ic_trans.doc_no=ap_ar_trans_detail.billing_no \n"
//                    + "                    and ic_trans.doc_date=ap_ar_trans_detail.billing_date) as balance_amount,branch_code  \n"
//                    + "                    from ic_trans  where  coalesce(last_status, 0)=0  and trans_flag=44 and (inquiry_type=0  or inquiry_type=2) and cust_code= ic_qt.cust_code \n"
//                    + "                    \n"
//                    + "                    union all select cust_code , doc_date , credit_date as due_date , \n"
//                    + "                    doc_no , trans_flag as doc_type , used_status , '' as ref_doc_no , \n"
//                    + "                    null as ref_doc_date , coalesce(total_amount,0) as amount , coalesce(total_amount,0)-(select coalesce(sum(coalesce(sum_pay_money,0)),0) \n"
//                    + "                    from ap_ar_trans_detail where coalesce(last_status, 0)=0 and trans_flag in (239) and ic_trans.doc_no=ap_ar_trans_detail.billing_no \n"
//                    + "                    and ic_trans.doc_date=ap_ar_trans_detail.billing_date ) as balance_amount,branch_code  from ic_trans  where  coalesce(last_status, 0)=0   \n"
//                    + "                    and (trans_flag=46 or trans_flag=93 or trans_flag=99 or trans_flag=95 or trans_flag=101)  and cust_code=ic_qt.cust_code \n"
//                    + "                    \n"
//                    + "                    union all select cust_code , doc_date , credit_date as due_date , doc_no , trans_flag as doc_type , used_status , '' as ref_doc_no , \n"
//                    + "                    null as ref_doc_date , -1*coalesce(total_amount,0) as amount , -1*(coalesce(total_amount,0)+(select coalesce(sum(coalesce(sum_pay_money,0)),0) \n"
//                    + "                    from ap_ar_trans_detail where coalesce(last_status, 0)=0 and trans_flag in (239) and ic_trans.doc_no=ap_ar_trans_detail.billing_no \n"
//                    + "                    and ic_trans.doc_date=ap_ar_trans_detail.billing_date)) as balance_amount,branch_code from ic_trans  where  coalesce(last_status, 0)=0 \n"
//                    + "                    and ((trans_flag=48 and inquiry_type in (0,2,4) ) or trans_flag=97 or trans_flag=103)  and cust_code=ic_qt.cust_code ) as xx \n"
//                    + "                    where balance_amount  <> 0 and doc_no = ap_ar.billing_no order by cust_code, doc_date, doc_no limit 1 ),0) as balance,\n"
//                    + "                    case when ap_ar.doc_no is not null THEN 'success' when ap_ar.doc_no is null and ap_inv.doc_no is not null THEN 'payment' when  ap_ar.doc_no is null and ap_inv.doc_no is null and ap_so.doc_no is not null THEN 'packing' when ic_soc.doc_no is not null THEN 'cancel' else 'pending' end as status\n"
//                    + "from ic_trans ic_qt left join \n"
//                    + "ic_trans ic_soc on ic_soc.doc_ref = ic_qt.doc_no and ic_soc.trans_flag = 31 left join \n"
//                    + "ap_ar_trans_detail ap_so on ap_so.billing_no = ic_qt.doc_no and ap_so.trans_flag = 36 left join \n"
//                    + "ap_ar_trans_detail ap_inv on ap_inv.billing_no = ap_so.doc_no and ap_inv.trans_flag = 44  left join \n"
//                    + "ic_trans ic_inv on ic_inv.doc_no = ap_inv.doc_no and ic_inv.trans_flag = 44  left join \n"
//                    + "ap_ar_trans_detail ap_ar on ap_ar.billing_no = ap_inv.doc_no and ap_ar.trans_flag = 239 left join "
//                    + "ic_trans_shipment its on its.doc_no = ic_qt.doc_no "
//                    + "where ic_qt.trans_flag = 30 and ic_qt.cust_code = '" + strCust + "' and ic_qt.doc_no = '" + strDocNo + "' order by doc_date desc limit 1 ) as temp where 1=1 ";
//            Statement __stmt1;
//            ResultSet __rs1;
//            System.out.println(__strQUERY1);
//            __stmt1 = __conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
//            __rs1 = __stmt1.executeQuery(__strQUERY1);
//
//            JSONArray __jsonArr = new JSONArray();
//            JSONObject obj = new JSONObject();
//            while (__rs1.next()) {
//                obj.put("remark_5", __rs1.getString("remark_5"));
//                obj.put("doc_no", __rs1.getString("doc_no"));
//                obj.put("doc_date", __rs1.getString("doc_date"));
//                obj.put("doc_time", __rs1.getString("doc_time"));
//                obj.put("cust_code", __rs1.getString("cust_code"));
//                obj.put("send_type", __rs1.getString("send_type"));
//                obj.put("send_date", __rs1.getString("send_date"));
//                obj.put("send_day", __rs1.getString("send_day"));
//                obj.put("total_amount", __rs1.getString("total_amount"));
//                obj.put("emp_code", __rs1.getString("emp_code"));
//                obj.put("emp_name", __rs1.getString("emp_name"));
//                obj.put("balance", __rs1.getString("balance"));
//                obj.put("address", __rs1.getString("address"));
//                obj.put("telephone", __rs1.getString("telephone"));
//                obj.put("address_name", __rs1.getString("address_name"));
//                obj.put("total_except_vat", __rs1.getString("total_except_vat"));
//                obj.put("total_after_vat", __rs1.getString("total_after_vat"));
//                obj.put("total_vat_value", __rs1.getString("total_vat_value"));
//                obj.put("items", new JSONArray());
//                if (__rs1.getString("status").equals("success") && Float.parseFloat(__rs1.getString("balance")) > 0) {
//                    obj.put("status", "partial");
//                } else {
//                    obj.put("status", __rs1.getString("status"));
//                }
//
//                String __strQUERYCount
//                        = "select item_code,item_name,qty,unit_code,price,wh_code,shelf_code,"
//                        + "stand_value,divide_value,ratio,sum_amount,item_type,set_ref_line,ref_guid "
//                        + "from ic_trans_detail where doc_no = '" + __rs1.getString("doc_no") + "' "
//                        + "order by line_number";
//
//                Statement __stmtTotal = __conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
//                ResultSet _rsTotal = __stmtTotal.executeQuery(__strQUERYCount);
//                JSONArray _jsonArrx = new JSONArray();
//                JSONArray items = new JSONArray();
//                Map<String, JSONObject> setMap = new HashMap<>();
//
//                while (_rsTotal.next()) {
//
//                    int itemType = _rsTotal.getInt("item_type");
//                    String setRefLine = _rsTotal.getString("set_ref_line");
//                    String refGuid = _rsTotal.getString("ref_guid");
//
//                    JSONObject objx = new JSONObject();
//                    objx.put("qty", _rsTotal.getBigDecimal("qty"));
//                    objx.put("item_code", _rsTotal.getString("item_code"));
//                    objx.put("item_name", _rsTotal.getString("item_name"));
//                    objx.put("unit_code", _rsTotal.getString("unit_code"));
//                    objx.put("wh_code", _rsTotal.getString("wh_code"));
//                    objx.put("shelf_code", _rsTotal.getString("shelf_code"));
//                    objx.put("stand_value", _rsTotal.getBigDecimal("stand_value"));
//                    objx.put("divide_value", _rsTotal.getBigDecimal("divide_value"));
//                    objx.put("ratio", _rsTotal.getBigDecimal("ratio"));
//                    objx.put("price", _rsTotal.getBigDecimal("price"));
//                    objx.put("sum_amount", _rsTotal.getBigDecimal("sum_amount"));
//                    objx.put("item_type", itemType);
//
//                    /* ===== ITEM ชุด ===== */
//                    if (itemType == 3) {
//                        objx.put("sub_item", new JSONArray());
//                        setMap.put(refGuid, objx);
//                        items.put(objx);
//                        continue;
//                    }
//
//                    /* ===== SUB ITEM ===== */
//                    if (setRefLine != null && !setRefLine.isEmpty()) {
//                        JSONObject parent = setMap.get(setRefLine);
//                        if (parent != null) {
//                            parent.getJSONArray("sub_item").put(objx);
//                        }
//                        continue;
//                    }
//
//                    /* ===== ITEM ปกติ ===== */
//                    items.put(objx);
//                }
//
//                obj.put("items", items);
//
//                _rsTotal.close();
//                __stmtTotal.close();
//             
//            }
//            __rs1.close();
//            __stmt1.close();
//            __conn.close();
//            __objResponse.put("data", obj);
//
//            __objResponse.put("success", true);
//
//        } catch (Exception ex) {
//            return Response.status(400).entity("{ERROR: " + ex.getMessage() + "}").build();
//        }
//        return Response.ok(String.valueOf(__objResponse), MediaType.APPLICATION_JSON).build();
//    }
    @GET
    @Path("/getOrderHeader")
    public Response getOrderHeader(
            @QueryParam("cust_code") String custCode,
            @QueryParam("doc_no") String docNo
    ) {
        String strProvider = "DATA";
        String strDatabaseName = "wawa2";

        JSONObject resp = new JSONObject().put("success", false);

        if (custCode == null || custCode.trim().isEmpty() || docNo == null || docNo.trim().isEmpty()) {
            return Response.status(400).entity("{ERROR: cust_code and doc_no are required}").build();
        }

        try {
            _routine routine = new _routine();
            try (Connection conn = routine._connect(strDatabaseName, _global.FILE_CONFIG(strProvider))) {

                // NOTE: นี่คือ query เดิมของคุณ (เฉพาะส่วน header/status/balance) แต่ทำเป็น parameterized
                String sql
                        = "select * from ( "
                        + "select "
                        + "  COALESCE(ic_inv.remark_5,'') as remark_5, "
                        + "  COALESCE(its.transport_name,'') as address, "
                        + "  COALESCE(its.transport_telephone,'') as telephone, "
                        + "  COALESCE(its.transport_address,'') as address_name, "
                        + "  ic_qt.doc_no, ic_qt.doc_date, ic_qt.doc_time, ic_qt.cust_code, "
                        + "  ic_qt.send_type, ic_qt.send_date, ic_qt.send_day, "
                        + "  ic_qt.sale_code as emp_code, "
                        + "  coalesce((select name_1 from erp_user where upper(code)=upper(ic_qt.sale_code) limit 1),'') as emp_name, "
                        + "  ic_qt.total_amount, ic_qt.total_except_vat, ic_qt.total_after_vat, ic_qt.total_vat_value, "
                        + // balance เดิม (คงไว้) - ใส่เหมือนเดิมทุกบรรทัด เพียงแต่ไม่ concat cust/doc
                        "  COALESCE((select balance_amount "
                        + "    from ( "
                        + "      select cust_code, doc_date, credit_date as due_date, doc_no, trans_flag as doc_type, used_status, doc_ref as ref_doc_no, doc_ref_date as ref_doc_date, "
                        + "             coalesce(total_amount,0) as amount, "
                        + "             coalesce(total_amount,0) - (select coalesce(sum(coalesce(sum_pay_money,0)),0) "
                        + "               from ap_ar_trans_detail "
                        + "               where coalesce(last_status,0)=0 and trans_flag in (239) "
                        + "                 and ic_trans.doc_no=ap_ar_trans_detail.billing_no "
                        + "                 and ic_trans.doc_date=ap_ar_trans_detail.billing_date) as balance_amount, "
                        + "             branch_code "
                        + "      from ic_trans "
                        + "      where coalesce(last_status,0)=0 and trans_flag=44 and (inquiry_type=0 or inquiry_type=2) and cust_code=ic_qt.cust_code "
                        + "      union all "
                        + "      select cust_code, doc_date, credit_date as due_date, doc_no, trans_flag as doc_type, used_status, '' as ref_doc_no, null as ref_doc_date, "
                        + "             coalesce(total_amount,0) as amount, "
                        + "             coalesce(total_amount,0) - (select coalesce(sum(coalesce(sum_pay_money,0)),0) "
                        + "               from ap_ar_trans_detail where coalesce(last_status,0)=0 and trans_flag in (239) "
                        + "                 and ic_trans.doc_no=ap_ar_trans_detail.billing_no "
                        + "                 and ic_trans.doc_date=ap_ar_trans_detail.billing_date) as balance_amount, "
                        + "             branch_code "
                        + "      from ic_trans "
                        + "      where coalesce(last_status,0)=0 and (trans_flag=46 or trans_flag=93 or trans_flag=99 or trans_flag=95 or trans_flag=101) and cust_code=ic_qt.cust_code "
                        + "      union all "
                        + "      select cust_code, doc_date, credit_date as due_date, doc_no, trans_flag as doc_type, used_status, '' as ref_doc_no, null as ref_doc_date, "
                        + "             -1*coalesce(total_amount,0) as amount, "
                        + "             -1*(coalesce(total_amount,0) + (select coalesce(sum(coalesce(sum_pay_money,0)),0) "
                        + "               from ap_ar_trans_detail where coalesce(last_status,0)=0 and trans_flag in (239) "
                        + "                 and ic_trans.doc_no=ap_ar_trans_detail.billing_no "
                        + "                 and ic_trans.doc_date=ap_ar_trans_detail.billing_date)) as balance_amount, "
                        + "             branch_code "
                        + "      from ic_trans "
                        + "      where coalesce(last_status,0)=0 and ((trans_flag=48 and inquiry_type in (0,2,4)) or trans_flag=97 or trans_flag=103) and cust_code=ic_qt.cust_code "
                        + "    ) as xx "
                        + "    where balance_amount <> 0 and doc_no = ap_ar.billing_no "
                        + "    order by cust_code, doc_date, doc_no limit 1 "
                        + "  ),0) as balance, "
                        + "  case "
                        + "    when ap_ar.doc_no is not null THEN 'success' "
                        + "    when ap_ar.doc_no is null and ap_inv.doc_no is not null THEN 'payment' "
                        + "    when ap_ar.doc_no is null and ap_inv.doc_no is null and ap_so.doc_no is not null THEN 'packing' "
                        + "    when ic_soc.doc_no is not null THEN 'cancel' "
                        + "    else 'pending' "
                        + "  end as status "
                        + "from ic_trans ic_qt "
                        + "left join ic_trans ic_soc on ic_soc.doc_ref = ic_qt.doc_no and ic_soc.trans_flag = 31 "
                        + "left join ap_ar_trans_detail ap_so on ap_so.billing_no = ic_qt.doc_no and ap_so.trans_flag = 36 "
                        + "left join ap_ar_trans_detail ap_inv on ap_inv.billing_no = ap_so.doc_no and ap_inv.trans_flag = 44 "
                        + "left join ic_trans ic_inv on ic_inv.doc_no = ap_inv.doc_no and ic_inv.trans_flag = 44 "
                        + "left join ap_ar_trans_detail ap_ar on ap_ar.billing_no = ap_inv.doc_no and ap_ar.trans_flag = 239 "
                        + "left join ic_trans_shipment its on its.doc_no = ic_qt.doc_no "
                        + "where ic_qt.trans_flag = 30 and ic_qt.cust_code = ? and ic_qt.doc_no = ? "
                        + "order by doc_date desc limit 1 "
                        + ") as temp where 1=1";

                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, custCode);
                    ps.setString(2, docNo);

                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) {
                            resp.put("success", true);
                            resp.put("data", JSONObject.NULL);
                            return Response.ok(resp.toString(), MediaType.APPLICATION_JSON).build();
                        }

                        JSONObject data = new JSONObject();
                        data.put("remark_5", rs.getString("remark_5"));
                        data.put("doc_no", rs.getString("doc_no"));
                        data.put("doc_date", rs.getString("doc_date"));
                        data.put("doc_time", rs.getString("doc_time"));
                        data.put("cust_code", rs.getString("cust_code"));
                        data.put("send_type", rs.getString("send_type"));
                        data.put("send_date", rs.getString("send_date"));
                        data.put("send_day", rs.getString("send_day"));
                        data.put("total_amount", rs.getString("total_amount"));
                        data.put("emp_code", rs.getString("emp_code"));
                        data.put("emp_name", rs.getString("emp_name"));
                        data.put("balance", rs.getString("balance"));
                        data.put("address", rs.getString("address"));
                        data.put("telephone", rs.getString("telephone"));
                        data.put("address_name", rs.getString("address_name"));
                        data.put("total_except_vat", rs.getString("total_except_vat"));
                        data.put("total_after_vat", rs.getString("total_after_vat"));
                        data.put("total_vat_value", rs.getString("total_vat_value"));

                        String status = rs.getString("status");
                        String balanceStr = rs.getString("balance");
                        try {
                            if ("success".equals(status) && balanceStr != null && Float.parseFloat(balanceStr) > 0) {
                                data.put("status", "partial");
                            } else {
                                data.put("status", status);
                            }
                        } catch (Exception ignore) {
                            data.put("status", status);
                        }

                        resp.put("success", true);
                        resp.put("data", data);
                        return Response.ok(resp.toString(), MediaType.APPLICATION_JSON).build();
                    }
                }
            }
        } catch (Exception ex) {
            return Response.status(400).entity("{ERROR: " + ex.getMessage() + "}").build();
        }
    }

    // ---------------------------
    // 2) DETAIL ENDPOINT (ITEMS) + PAGINATION + SEARCH
    // ---------------------------
    @GET
    @Path("/getOrderDetail")
    public Response getOrderDetail(
            @QueryParam("cust_code") String custCode,
            @QueryParam("doc_no") String docNo,
            @QueryParam("page") Integer page,
            @QueryParam("page_size") Integer pageSize,
            @QueryParam("q") String q
    ) {
        String strProvider = "DATA";
        String strDatabaseName = "wawa2";

        JSONObject resp = new JSONObject().put("success", false);

        if (custCode == null || custCode.trim().isEmpty() || docNo == null || docNo.trim().isEmpty()) {
            return Response.status(400).entity("{ERROR: cust_code and doc_no are required}").build();
        }

        int p = safePage(page);
        int ps = safePageSize(pageSize);
        int offset = (p - 1) * ps;

        boolean hasQ = (q != null && !q.trim().isEmpty());
        String qLike = hasQ ? likeParam(q) : null;

        try {
            _routine routine = new _routine();
            try (Connection conn = routine._connect(strDatabaseName, _global.FILE_CONFIG(strProvider))) {

                // ===== common base where =====
                String baseWhere
                        = " from ic_trans_detail d "
                        + " where d.doc_no = ? "
                        + "   and (d.item_type = 3 or coalesce(d.set_ref_line,'') = '') "
                        + "   and exists (select 1 from ic_trans t where t.doc_no = d.doc_no and t.trans_flag = 30 and t.cust_code = ?) ";

                // ===== search clause (ใช้เฉพาะเมื่อ hasQ=true) =====
                String searchClause
                        = "   and ( d.item_code ilike ? "
                        + "         or d.item_name ilike ? "
                        + "         or ( d.item_type = 3 "
                        + "              and coalesce(d.ref_guid,'') <> '' "
                        + "              and exists (select 1 from ic_trans_detail s "
                        + "                          where s.doc_no = d.doc_no "
                        + "                            and s.set_ref_line = d.ref_guid "
                        + "                            and coalesce(s.set_ref_line,'') <> '' "
                        + "                            and (s.item_code ilike ? or s.item_name ilike ?) ) "
                        + "            ) "
                        + "       ) ";

                // =========================
                // 2.1) COUNT top-level items
                // =========================
                String sqlCount = "select count(*) as cnt " + baseWhere + (hasQ ? searchClause : "");

                long totalItems;
                try (PreparedStatement psCount = conn.prepareStatement(sqlCount)) {

                    int idx = 1;
                    psCount.setString(idx++, docNo);
                    psCount.setString(idx++, custCode);

                    if (hasQ) {
                        psCount.setString(idx++, qLike); // d.item_code
                        psCount.setString(idx++, qLike); // d.item_name
                        psCount.setString(idx++, qLike); // s.item_code
                        psCount.setString(idx++, qLike); // s.item_name
                    }

                    try (ResultSet rs = psCount.executeQuery()) {
                        rs.next();
                        totalItems = rs.getLong("cnt");
                    }
                }

                long totalPages = (totalItems + ps - 1) / ps;

                // =========================
                // 2.2) SELECT top-level items by page
                // =========================
                String sqlTop
                        = "select d.item_code, d.item_name, d.qty, d.unit_code, d.price, d.wh_code, d.shelf_code, "
                        + "       d.stand_value, d.divide_value, d.ratio, d.sum_amount, "
                        + "       d.item_type, d.set_ref_line, d.ref_guid, d.line_number "
                        + baseWhere
                        + (hasQ ? searchClause : "")
                        + " order by d.line_number "
                        + " limit ? offset ?";

                JSONArray topItemsArr = new JSONArray();
                Map<String, JSONObject> setMap = new HashMap<>();
                List<String> parentGuids = new ArrayList<>();

                try (PreparedStatement psTop = conn.prepareStatement(sqlTop)) {

                    int idx = 1;
                    psTop.setString(idx++, docNo);
                    psTop.setString(idx++, custCode);

                    if (hasQ) {
                        psTop.setString(idx++, qLike);
                        psTop.setString(idx++, qLike);
                        psTop.setString(idx++, qLike);
                        psTop.setString(idx++, qLike);
                    }

                    psTop.setInt(idx++, ps);
                    psTop.setInt(idx++, offset);

                    try (ResultSet rs = psTop.executeQuery()) {
                        while (rs.next()) {
                            int itemType = rs.getInt("item_type");
                            String refGuid = rs.getString("ref_guid");

                            JSONObject it = new JSONObject();
                            it.put("qty", rs.getBigDecimal("qty"));
                            it.put("item_code", rs.getString("item_code"));
                            it.put("item_name", rs.getString("item_name"));
                            it.put("unit_code", rs.getString("unit_code"));
                            it.put("wh_code", rs.getString("wh_code"));
                            it.put("shelf_code", rs.getString("shelf_code"));
                            it.put("stand_value", rs.getBigDecimal("stand_value"));
                            it.put("divide_value", rs.getBigDecimal("divide_value"));
                            it.put("ratio", rs.getBigDecimal("ratio"));
                            it.put("price", rs.getBigDecimal("price"));
                            it.put("sum_amount", rs.getBigDecimal("sum_amount"));
                            it.put("item_type", itemType);
                            it.put("set_ref_line", rs.getString("set_ref_line"));
                            it.put("ref_guid", refGuid);

                            if (itemType == 3) {
                                it.put("sub_item", new JSONArray());
                                setMap.put(refGuid, it);
                                parentGuids.add(refGuid);
                            }

                            topItemsArr.put(it);
                        }
                    }
                }

                // =========================
                // 2.3) Fetch sub items for the set parents in this page
                // - ถ้าไม่มี q: ดึง sub_item ทั้งหมดของชุด
                // - ถ้ามี q: กรอง sub_item ให้ match q (ตามพฤติกรรมเดิมของคุณ)
                // =========================
                if (!parentGuids.isEmpty()) {
                    StringBuilder in = new StringBuilder();
                    for (int i = 0; i < parentGuids.size(); i++) {
                        if (i > 0) {
                            in.append(",");
                        }
                        in.append("?");
                    }

                    String subBase
                            = "select item_code, item_name, qty, unit_code, price, wh_code, shelf_code, "
                            + "       stand_value, divide_value, ratio, sum_amount, item_type, set_ref_line, ref_guid, line_number "
                            + "from ic_trans_detail "
                            + "where doc_no = ? "
                            + "  and set_ref_line in (" + in + ") ";

                    String subSearch = " and (item_code ilike ? or item_name ilike ?) ";

                    String sqlSub = subBase + (hasQ ? subSearch : "") + " order by set_ref_line, line_number";

                    try (PreparedStatement psSub = conn.prepareStatement(sqlSub)) {
                        int idx = 1;
                        psSub.setString(idx++, docNo);

                        for (String g : parentGuids) {
                            psSub.setString(idx++, g);
                        }

                        if (hasQ) {
                            psSub.setString(idx++, qLike);
                            psSub.setString(idx++, qLike);
                        }

                        try (ResultSet rs = psSub.executeQuery()) {
                            while (rs.next()) {
                                String parentGuid = rs.getString("set_ref_line");
                                JSONObject parent = setMap.get(parentGuid);
                                if (parent == null) {
                                    continue;
                                }

                                JSONObject sub = new JSONObject();
                                sub.put("qty", rs.getBigDecimal("qty"));
                                sub.put("item_code", rs.getString("item_code"));
                                sub.put("item_name", rs.getString("item_name"));
                                sub.put("unit_code", rs.getString("unit_code"));
                                sub.put("wh_code", rs.getString("wh_code"));
                                sub.put("shelf_code", rs.getString("shelf_code"));
                                sub.put("stand_value", rs.getBigDecimal("stand_value"));
                                sub.put("divide_value", rs.getBigDecimal("divide_value"));
                                sub.put("ratio", rs.getBigDecimal("ratio"));
                                sub.put("price", rs.getBigDecimal("price"));
                                sub.put("sum_amount", rs.getBigDecimal("sum_amount"));
                                sub.put("item_type", rs.getInt("item_type"));
                                sub.put("set_ref_line", parentGuid);
                                sub.put("ref_guid", rs.getString("ref_guid"));

                                parent.getJSONArray("sub_item").put(sub);
                            }
                        }
                    }
                }

                JSONObject data = new JSONObject();
                data.put("doc_no", docNo);
                data.put("items", topItemsArr);

                JSONObject paging = new JSONObject();
                paging.put("page", p);
                paging.put("page_size", ps);
                paging.put("total_items", Long.valueOf(totalItems));
                paging.put("total_pages", Long.valueOf(totalPages));

                resp.put("success", true);
                resp.put("paging", paging);
                resp.put("data", data);

                return Response.ok(resp.toString(), MediaType.APPLICATION_JSON).build();
            }

        } catch (Exception ex) {
            return Response.status(400).entity("{ERROR: " + ex.getMessage() + "}").build();
        }
    }

    @GET
    @Path("/getDocList")
    public Response getDocList(
            @QueryParam("cust_code") String strCust,
            @QueryParam("trans_flag") String strTrans
    ) {
        String strProvider = "DATA";
        String strDatabaseName = "wawa2";
        JSONObject __objResponse = new JSONObject();
        __objResponse.put("success", false);
        try {
            _routine __routine = new _routine();
            Connection __conn = __routine._connect(strDatabaseName, _global.FILE_CONFIG(strProvider));
            String where = "";
            if (!strTrans.equals("")) {
                where = " and ic.trans_flag = " + strTrans;
            } else {
                where = " and ic.trans_flag in (40,44,48,46)";
            }
            // String __strQUERY1 = "select coalesce(remark,'') as remark ,trans_flag,doc_no,doc_date,doc_time,cust_code,send_type,total_amount,sale_code as emp_code,coalesce((select name_1 from erp_user where upper(code) = upper(sale_code) limit 1),'') as emp_name from ic_trans where cust_code = '" + strCust + "' and trans_flag = '" + strTrans + "' order by doc_date limit 50 ";
            String __strQUERY1 = "WITH SUM_CN AS (\n"
                    + "select b.ref_doc_no as ref_doc_no,\n"
                    + "sum(a.total_amount) as cn_total_amount,\n"
                    + "sum(a.total_except_vat) as cn_total_except_vat,\n"
                    + "sum(a.total_after_vat) as cn_total_after_vat,\n"
                    + "sum(a.total_vat_value) as cn_total_vat_value\n"
                    + "from ic_trans a\n"
                    + "left join ic_trans_detail b on a.doc_no=b.doc_no\n"
                    + "\n"
                    + "group by b.ref_doc_no\n"
                    + ")\n"
                    + "\n"
                    + "SELECT\n"
                    + "    ic.inquiry_type,\n"
                    + "    ic.last_status,\n"
                    + "    ic.trans_flag,\n"
                    + "    ic.send_type,\n"
                    + "    ic.doc_no,\n"
                    + "    ic.doc_date,\n"
                    + "    ic.cust_code,\n"
                    + "    ic.doc_time,\n"
                    + "    COALESCE((SELECT name_1 FROM erp_user WHERE UPPER(code) = UPPER(ic.sale_code) LIMIT 1), '') AS emp_name,\n"
                    + "    COALESCE(ic.sale_code, '') AS emp_code,\n"
                    + "    ic.remark,\n"
                    + "    ic.doc_group AS status,\n"
                    + "    COALESCE(ic.total_discount, 0) AS total_discount,\n"
                    + "    COALESCE(ic.discount_word, '') AS discount_word,\n"
                    + "    COALESCE((\n"
                    + "        SELECT SUM(balance_amount)\n"
                    + "        FROM (\n"
                    + "            SELECT cust_code, doc_date, credit_date AS due_date, doc_no, trans_flag AS doc_type, used_status,\n"
                    + "                   doc_ref AS ref_doc_no, doc_ref_date AS ref_doc_date,\n"
                    + "                   COALESCE(total_amount, 0) AS amount,\n"
                    + "                   COALESCE(total_amount, 0) - (\n"
                    + "                       SELECT COALESCE(SUM(COALESCE(sum_pay_money, 0)), 0)\n"
                    + "                       FROM ap_ar_trans_detail\n"
                    + "                       WHERE COALESCE(last_status, 0) = 0\n"
                    + "                         AND trans_flag IN (239)\n"
                    + "                         AND ic_trans.doc_no = ap_ar_trans_detail.billing_no\n"
                    + "                         AND ic_trans.doc_date = ap_ar_trans_detail.billing_date\n"
                    + "                   ) AS balance_amount,\n"
                    + "                   branch_code\n"
                    + "            FROM ic_trans\n"
                    + "            WHERE COALESCE(last_status, 0) = 0\n"
                    + "              AND trans_flag = 44\n"
                    + "              AND (inquiry_type = 0 OR inquiry_type = 2)\n"
                    + "              AND cust_code = ic.cust_code\n"
                    + "\n"
                    + "            UNION ALL\n"
                    + "\n"
                    + "            SELECT cust_code, doc_date, credit_date AS due_date, doc_no, trans_flag AS doc_type, used_status,\n"
                    + "                   '' AS ref_doc_no, NULL AS ref_doc_date,\n"
                    + "                   COALESCE(total_amount, 0) AS amount,\n"
                    + "                   COALESCE(total_amount, 0) - (\n"
                    + "                       SELECT COALESCE(SUM(COALESCE(sum_pay_money, 0)), 0)\n"
                    + "                       FROM ap_ar_trans_detail\n"
                    + "                       WHERE COALESCE(last_status, 0) = 0\n"
                    + "                         AND trans_flag IN (239)\n"
                    + "                         AND ic_trans.doc_no = ap_ar_trans_detail.billing_no\n"
                    + "                         AND ic_trans.doc_date = ap_ar_trans_detail.billing_date\n"
                    + "                   ) AS balance_amount,\n"
                    + "                   branch_code\n"
                    + "            FROM ic_trans\n"
                    + "            WHERE COALESCE(last_status, 0) = 0\n"
                    + "              AND trans_flag IN (46, 93, 99, 95, 101)\n"
                    + "              AND cust_code = ic.cust_code\n"
                    + "\n"
                    + "            UNION ALL\n"
                    + "\n"
                    + "            SELECT cust_code, doc_date, credit_date AS due_date, doc_no, trans_flag AS doc_type, used_status,\n"
                    + "                   '' AS ref_doc_no, NULL AS ref_doc_date,\n"
                    + "                   -1 * COALESCE(total_amount, 0) AS amount,\n"
                    + "                   -1 * (COALESCE(total_amount, 0) + (\n"
                    + "                       SELECT COALESCE(SUM(COALESCE(sum_pay_money, 0)), 0)\n"
                    + "                       FROM ap_ar_trans_detail\n"
                    + "                       WHERE COALESCE(last_status, 0) = 0\n"
                    + "                         AND trans_flag IN (239)\n"
                    + "                         AND ic_trans.doc_no = ap_ar_trans_detail.billing_no\n"
                    + "                         AND ic_trans.doc_date = ap_ar_trans_detail.billing_date\n"
                    + "                   )) AS balance_amount,\n"
                    + "                   branch_code\n"
                    + "            FROM ic_trans\n"
                    + "            WHERE COALESCE(last_status, 0) = 0\n"
                    + "              AND (\n"
                    + "                  (trans_flag = 48 AND inquiry_type IN (0, 2, 4)) OR\n"
                    + "                  trans_flag IN (97, 103)\n"
                    + "              )\n"
                    + "              AND cust_code = ic.cust_code\n"
                    + "        ) AS xx\n"
                    + "        WHERE balance_amount <> 0\n"
                    + "          AND doc_no = ar.doc_no\n"
                    + "  GROUP BY cust_code, doc_date, doc_no \n"
                    + "        ORDER BY cust_code, doc_date, doc_no\n"
                    + "    ), 0) AS balance,\n"
                    + "    COALESCE(cus.name_1, '') AS cust_name,\n"
                    + "    COALESCE(ar.doc_no, '') AS ar_no,\n"
                    + "    ic.total_amount-coalesce((select cn_total_amount from SUM_CN where ic.doc_no=SUM_CN.ref_doc_no),0) as total_amount,"
                    + "    coalesce((select cn_total_amount from SUM_CN where ic.doc_no=SUM_CN.ref_doc_no),0) as cn_total_amount "
                    + " FROM ic_trans ic\n"
                    + " LEFT JOIN ar_customer cus ON cus.code = ic.cust_code\n"
                    + " LEFT JOIN ap_ar_trans_detail ar ON ar.billing_no = ic.doc_no AND ar.trans_flag = 239\n"
                    + " WHERE 1 = 1 "
                    + "  AND ic.cust_code = '" + strCust + "' " + where
                    + " ORDER BY ic.create_datetime DESC, ic.doc_no ASC;";

            Statement __stmt1;
            ResultSet __rs1;
            System.out.println(__strQUERY1);
            __stmt1 = __conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            __rs1 = __stmt1.executeQuery(__strQUERY1);

            JSONArray __jsonArr = new JSONArray();

            while (__rs1.next()) {
                JSONObject obj = new JSONObject();

                obj.put("inquiry_type", __rs1.getString("inquiry_type"));
                obj.put("trans_flag", __rs1.getString("trans_flag"));
                obj.put("last_status", __rs1.getString("last_status"));
                obj.put("doc_no", __rs1.getString("doc_no"));
                obj.put("doc_date", __rs1.getString("doc_date"));
                obj.put("doc_time", __rs1.getString("doc_time"));
                obj.put("cust_code", __rs1.getString("cust_code"));
                obj.put("send_type", __rs1.getString("send_type"));
                obj.put("total_amount", __rs1.getString("total_amount"));
                obj.put("emp_code", __rs1.getString("emp_code"));
                obj.put("emp_name", __rs1.getString("emp_name"));
                obj.put("remark", __rs1.getString("remark"));

                obj.put("trans_flag", __rs1.getString("trans_flag"));
                obj.put("doc_no", __rs1.getString("doc_no"));
                obj.put("ar_no", __rs1.getString("ar_no"));

                obj.put("doc_date", __rs1.getString("doc_date"));
                obj.put("cust_code", __rs1.getString("cust_code"));
                obj.put("doc_time", __rs1.getString("doc_time"));

                obj.put("total_discount", __rs1.getString("total_discount"));
                obj.put("balance", __rs1.getString("balance"));

                obj.put("ar_no", __rs1.getString("ar_no"));
                obj.put("discount_word", __rs1.getString("discount_word"));
                obj.put("status", __rs1.getString("status"));
                obj.put("cust_name", __rs1.getString("cust_name"));
                obj.put("cn_total_amount", __rs1.getString("cn_total_amount"));
                obj.put("total_amount", __rs1.getString("total_amount"));
                obj.put("remark", __rs1.getString("remark"));
                __jsonArr.put(obj);
            }
            __rs1.close();
            __stmt1.close();
            __conn.close();
            __objResponse.put("data", __jsonArr);

            __objResponse.put("success", true);

        } catch (Exception ex) {
            return Response.status(400).entity("{ERROR: " + ex.getMessage() + "}").build();
        }
        return Response.ok(String.valueOf(__objResponse), MediaType.APPLICATION_JSON).build();
    }

    @GET
    @Path("/getTotalBalance")
    public Response getTotalBalance(
            @QueryParam("cust_code") String strCust
    ) {
        String strProvider = "DATA";
        String strDatabaseName = "wawa2";
        JSONObject __objResponse = new JSONObject();
        __objResponse.put("success", false);
        try {
            _routine __routine = new _routine();
            Connection __conn = __routine._connect(strDatabaseName, _global.FILE_CONFIG(strProvider));
            String where = "";

            // String __strQUERY1 = "select coalesce(remark,'') as remark ,trans_flag,doc_no,doc_date,doc_time,cust_code,send_type,total_amount,sale_code as emp_code,coalesce((select name_1 from erp_user where upper(code) = upper(sale_code) limit 1),'') as emp_name from ic_trans where cust_code = '" + strCust + "' and trans_flag = '" + strTrans + "' order by doc_date limit 50 ";
            String __strQUERY1 = "select \n"
                    + "ar_balance as total_balance \n"
                    + "from (\n"
                    + "select \n"
                    + "sum(balance_amount) as ar_balance\n"
                    + "from (select cust_code\n"
                    + ",doc_date\n"
                    + ",due_date\n"
                    + ",doc_no\n"
                    + ",trans_flag(trans_flag) as doc_type\n"
                    + ",used_status\n"
                    + ",doc_ref as ref_doc_no\n"
                    + ",doc_ref_date as ref_doc_date\n"
                    + ",coalesce(total_amount,0) as amount,coalesce(total_amount,0)-(select coalesce(sum(coalesce(sum_pay_money,0)),0) from ap_ar_trans_detail where coalesce(last_status, 0)=0 and trans_flag in (239) and ic_trans.doc_no=ap_ar_trans_detail.billing_no and ic_trans.doc_date=ap_ar_trans_detail.billing_date and doc_date <= date(now())) as balance_amount from ic_trans where coalesce(last_status, 0)=0 and trans_flag=44 and (inquiry_type=0  or inquiry_type=2)  and doc_date <= date(now()) \n"
                    + "union all select cust_code,doc_date,due_date,doc_no,trans_flag(trans_flag) as doc_type,used_status,'' as ref_doc_no,null as ref_doc_date,coalesce(total_amount,0) as amount,coalesce(total_amount,0)-(select coalesce(sum(coalesce(sum_pay_money,0)),0) from ap_ar_trans_detail where coalesce(last_status, 0)=0 and trans_flag in (239) and ic_trans.doc_no=ap_ar_trans_detail.billing_no and ic_trans.doc_date=ap_ar_trans_detail.billing_date and doc_date <= date(now())) as balance_amount from ic_trans where coalesce(last_status, 0)=0 and (trans_flag=46 or trans_flag=93 or trans_flag=99 or trans_flag=95 or trans_flag=101) and doc_date <= date(now()) \n"
                    + "union all select cust_code,doc_date,due_date,doc_no,trans_flag(trans_flag) as doc_type,used_status,'' as ref_doc_no,null as ref_doc_date,-1*coalesce(total_amount,0) as amount,-1*(coalesce(total_amount,0)+(select coalesce(sum(coalesce(sum_pay_money,0)),0) from ap_ar_trans_detail where coalesce(last_status, 0)=0 and trans_flag in (239) and ic_trans.doc_no=ap_ar_trans_detail.billing_no and ic_trans.doc_date=ap_ar_trans_detail.billing_date and doc_date <= date(now()))) as balance_amount from ic_trans where coalesce(last_status, 0)=0 and ((trans_flag=48 and inquiry_type in (0,2,4) ) or trans_flag=97 or trans_flag=103) and doc_date <= date(now())\n"
                    + ") as temp2  where doc_no <> '' and cust_code = '" + strCust + "' \n"
                    + ") as temp3  where ar_balance<>0 ;";

            Statement __stmt1;
            ResultSet __rs1;
            System.out.println(__strQUERY1);
            __stmt1 = __conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            __rs1 = __stmt1.executeQuery(__strQUERY1);

            JSONArray __jsonArr = new JSONArray();
            float total_balance = 0;
            while (__rs1.next()) {

                total_balance += __rs1.getFloat("total_balance");
            }

            __rs1.close();
            __stmt1.close();
            __conn.close();
            __objResponse.put("total_balance", total_balance);

            __objResponse.put("success", true);

        } catch (Exception ex) {
            return Response.status(400).entity("{ERROR: " + ex.getMessage() + "}").build();
        }
        return Response.ok(String.valueOf(__objResponse), MediaType.APPLICATION_JSON).build();
    }

    @GET
    @Path("/getDocDetail")
    public Response getDocDetail(
            @QueryParam("cust_code") String strCust,
            @QueryParam("doc_no") String strDocNo
    ) {
        String strProvider = "DATA";
        String strDatabaseName = "wawa2";
        JSONObject __objResponse = new JSONObject();
        __objResponse.put("success", false);
        try {
            _routine __routine = new _routine();
            Connection __conn = __routine._connect(strDatabaseName, _global.FILE_CONFIG(strProvider));

            String __strQUERY1 = "select *,sale_code as emp_code,coalesce((select name_1 from erp_user where upper(code) = upper(sale_code) limit 1),'') as emp_name from ic_trans where cust_code = '" + strCust + "' and doc_no = '" + strDocNo + "' ";
            Statement __stmt1;
            ResultSet __rs1;

            __stmt1 = __conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            __rs1 = __stmt1.executeQuery(__strQUERY1);

            JSONArray __jsonArr = new JSONArray();
            JSONObject obj = new JSONObject();
            while (__rs1.next()) {

                obj.put("remark_5", __rs1.getString("remark_5"));
                obj.put("doc_no", __rs1.getString("doc_no"));
                obj.put("doc_date", __rs1.getString("doc_date"));
                obj.put("doc_time", __rs1.getString("doc_time"));
                obj.put("cust_code", __rs1.getString("cust_code"));
                obj.put("send_type", __rs1.getString("send_type"));
                obj.put("total_amount", __rs1.getString("total_amount"));
                obj.put("emp_code", __rs1.getString("emp_code"));
                obj.put("emp_name", __rs1.getString("emp_name"));
                obj.put("items", new JSONArray());

                String __strQUERYCount = "select qty,item_code,item_name,qty,unit_code,price,wh_code,shelf_code,stand_value,divide_value,ratio,sum_amount from ic_trans_detail where doc_no = '" + __rs1.getString("doc_no") + "'";
                Statement __stmtTotal = __conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
                ResultSet _rsTotal = __stmtTotal.executeQuery(__strQUERYCount);
                JSONArray _jsonArrx = new JSONArray();
                while (_rsTotal.next()) {

                    JSONObject objx = new JSONObject();
                    objx.put("item_code", _rsTotal.getString("item_code"));
                    objx.put("item_name", _rsTotal.getString("item_name"));
                    objx.put("unit_code", _rsTotal.getString("unit_code"));
                    objx.put("wh_code", _rsTotal.getString("wh_code"));
                    objx.put("shelf_code", _rsTotal.getString("shelf_code"));
                    objx.put("stand_value", _rsTotal.getString("stand_value"));
                    objx.put("qty", _rsTotal.getString("qty"));
                    objx.put("divide_value", _rsTotal.getString("divide_value"));
                    objx.put("ratio", _rsTotal.getString("ratio"));
                    objx.put("price", _rsTotal.getString("price"));
                    objx.put("sum_amount", _rsTotal.getString("sum_amount"));
                    _jsonArrx.put(objx);

                }
                _rsTotal.close();
                __stmtTotal.close();
                obj.put("items", _jsonArrx);
            }
            __rs1.close();
            __stmt1.close();
            __conn.close();
            __objResponse.put("data", obj);

            __objResponse.put("success", true);

        } catch (Exception ex) {
            return Response.status(400).entity("{ERROR: " + ex.getMessage() + "}").build();
        }
        return Response.ok(String.valueOf(__objResponse), MediaType.APPLICATION_JSON).build();
    }

    @GET
    @Path("/getProductList")
    public Response getProductList(
            @QueryParam("cust_code") String strCustCode,
            @QueryParam("search") String strSearch,
            @QueryParam("category") String strCategory,
            @QueryParam("offset") String strOffset,
            @QueryParam("premium") String strPremium,
            @QueryParam("ispromotion") String strPromotion,
            @QueryParam("isstock") String strStock,
            @QueryParam("favorite") String strFavorite,
            @QueryParam("isproductset") String strProductSet,
            @QueryParam("limit") String strLimit
    ) {
        String strProvider = "DATA";
        String strDatabaseName = "wawa2";
        JSONObject __objResponse = new JSONObject();
        __objResponse.put("success", false);
        try {

            String _where = "";
            StringBuilder __where = new StringBuilder();
            String _whereFinal = "";

            String stockQtyExpr
                    = "((select balance_qty from ic_inventory where code=b.code) / "
                    + " NULLIF( ((select unit_standard_stand_value from ic_inventory where code=b.code) / "
                    + "         NULLIF((select unit_standard_divide_value from ic_inventory where code=b.code),0) ), 0))";

            if (strSearch != null && strSearch.trim().length() > 0) {
                String[] __fieldList = {"name_1", "code", "name_eng_2"};
                String[] __keyword = strSearch.trim().split(" ");
                for (int __field = 0; __field < __fieldList.length; __field++) {
                    if (__keyword.length > 0) {
                        if (__where.length() > 0) {
                            __where.append(" or ");
                        } else {
                            __where.append("  ");
                        }
                        __where.append("(");
                        for (int __loop = 0; __loop < __keyword.length; __loop++) {
                            if (__loop > 0) {
                                __where.append(" and ");
                            }
                            __where.append("upper(").append(__fieldList[__field])
                                    .append(") like '%").append(__keyword[__loop].toUpperCase()).append("%'");
                        }
                        __where.append(")");
                    }
                }
                _where += " and (" + __where.toString() + ") ";
            }

            _whereFinal = _where;

            if (strCategory != null && strCategory.trim().length() > 0) {
                _whereFinal += " and b.item_category='" + strCategory + "' ";
            }

            if ("1".equals(strPremium)) {
                _whereFinal += " and c.is_premium='1' ";
            }
            if ("1".equals(strProductSet)) {
                _whereFinal += " and b.item_type='3' ";
            }
            if ("1".equals(strFavorite)) {
                _whereFinal += " and arc.status='1' ";
            }

            if ("1".equals(strPromotion)) {
                _whereFinal += "   and coalesce "
                        + "  ((select ic_code from ic_inventory_price where ic_code = b.code  and ((cust_code = '' or cust_code = '" + strCustCode + "' "
                        + "  ) and (cust_group_1 = '' or cust_group_1 = (SELECT ar_customer_detail.group_main FROM ar_customer_detail WHERE ar_customer_detail.ar_code ='" + strCustCode + "'))) limit 1),'') != '' ";
            }

            // --- เงื่อนไขใหม่: ถ้า isstock = "1" ให้ดึงเฉพาะ stock > minimum_qty ---
            if ("1".equals(strStock)) {
                _whereFinal += " and ((" + stockQtyExpr + ") > ROUND(coalesce(c.minimum_qty,0))) ";
            }

            String __strQUERY1
                    = "select b.code as item_code, b.name_1 as item_name, b.unit_cost,b.item_type, "
                    + " (case when (" + stockQtyExpr + ") <= ROUND(coalesce(c.minimum_qty,0)) then '1' else '0' end) as sold_out,"
                    + " case when coalesce(b.item_grade,'') = 'R' then '1' else '0' end as is_return,"
                    + " case when coalesce((select ic_code from ic_inventory_price where ic_code = b.code  and from_date <= 'now()' and to_date >= 'now()' and ((cust_code = '' or cust_code = '" + strCustCode + "') and (cust_group_1 = '' or cust_group_1=(SELECT ar_customer_detail.group_main FROM ar_customer_detail WHERE ar_customer_detail.ar_code='" + strCustCode + "'))) limit 1),'') != '' then '1' else 0 end as is_promotion,"
                    + " coalesce(arc.status,0) as favorite_item "
                    + " from ic_inventory b "
                    + " left join ic_inventory_detail c on b.code=c.ic_code "
                    + " left join ar_item_by_customer arc on arc.ic_code = b.code and arc.ar_code='" + strCustCode + "' "
                    + " where b.item_pattern='[W]' " + _whereFinal + " ";

            String __strQUERYCount
                    = "select count(b.code) as xcount "
                    + " from ic_inventory b "
                    + " left join ic_inventory_detail c on b.code=c.ic_code "
                    + " left join ar_item_by_customer arc on arc.ic_code = b.code and arc.ar_code='" + strCustCode + "' "
                    + " where b.item_pattern='[W]' " + _whereFinal + " ";

            Statement __stmt1;
            ResultSet __rs1;
            System.out.println(__strQUERY1);
            _routine __routine = new _routine();
            Connection __conn = __routine._connect(strDatabaseName, _global.FILE_CONFIG(strProvider));

            __stmt1 = __conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            __rs1 = __stmt1.executeQuery(__strQUERY1 + " offset " + strOffset + " limit " + strLimit);

            Statement __stmtTotal = __conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            ResultSet _rsTotal = __stmtTotal.executeQuery(__strQUERYCount);

            JSONArray __jsonArr = new JSONArray();
            while (__rs1.next()) {
                JSONObject obj = new JSONObject();
                obj.put("item_code", __rs1.getString("item_code"));
                obj.put("item_name", __rs1.getString("item_name"));
                obj.put("item_type", __rs1.getString("item_type"));
                obj.put("sold_out", __rs1.getString("sold_out"));
                obj.put("is_promotion", __rs1.getString("is_promotion"));
                obj.put("favorite_item", __rs1.getString("favorite_item"));
                obj.put("is_return", __rs1.getString("is_return"));
                __jsonArr.put(obj);
            }
            __rs1.close();
            __stmt1.close();

            JSONObject objPage = new JSONObject();
            while (_rsTotal.next()) {
                objPage.put("total", _rsTotal.getInt("xcount"));
                objPage.put("perPage", Integer.parseInt(strLimit));
                objPage.put("page", Integer.parseInt(strOffset) / Integer.parseInt(strLimit));
                objPage.put("totalPage", Math.ceil(Double.parseDouble(_rsTotal.getString("xcount")) / Double.parseDouble(strLimit)));
            }
            _rsTotal.close();
            __stmtTotal.close();

            __conn.close();

            __objResponse.put("success", true);
            __objResponse.put("data", __jsonArr);
            __objResponse.put("pagination", objPage);
        } catch (Exception ex) {
            return Response.status(400).entity("{ERROR: " + ex.getMessage() + "}").build();
        }
        return Response.ok(String.valueOf(__objResponse), MediaType.APPLICATION_JSON).build();
    }

    @GET
    @Path("/getProductDetail")
    public Response getProductDetail(
            @QueryParam("cust_code") String strCustCode,
            @QueryParam("item_code") String strItemCode
    ) {
        String strProvider = "DATA";
        String strDatabaseName = "wawa2";
        JSONObject __objResponse = new JSONObject();
        __objResponse.put("success", false);
        try {
            _routine __routine = new _routine();
            Connection __conn = __routine._connect(strDatabaseName, _global.FILE_CONFIG(strProvider));

            String strVatRate = "7";

            String __strQUERY1 = "with balance_stock as (\n"
                    + " select ic_code,sum(balance_qty) as sum_balance_qty\n"
                    + " from sml_ic_function_stock_balance_warehouse_location('NOW()','" + strItemCode + "', 'MMA01', '') \n"
                    + " where balance_qty > 0 group by ic_code\n"
                    + " ) "
                    + " select a.ic_code,b.name_1 as item_name,a.code as unit_code,b.item_type,"
                    + " case when coalesce(b.item_grade,'') = upper('r') then '1' else '0' end as is_return,"
                    + " coalesce(b.description,'') as description,"
                    + " coalesce((select sum_balance_qty from balance_stock g where g.ic_code=a.ic_code limit 1),0) as sum_balance_qty,\n"
                    + " --coalesce((select sum_balance_qty from balance_stock g where g.ic_code=a.ic_code limit 1),0)/coalesce(a.ratio,0) as xxx,\n"
                    + " trunc(coalesce((select sum_balance_qty from balance_stock g where g.ic_code=a.ic_code limit 1),0)/coalesce(a.ratio,0),0) as balance_qty,--a.ratio,\n"
                    + " (Case when coalesce((select sum_balance_qty from balance_stock g where g.ic_code=a.ic_code limit 1),0) <= ROUND(coalesce(c.minimum_qty,0)) then '1' else '0' end) as sold_out,\n"
                    + " coalesce(((select sum(qty) from ic_trans_detail e where a.ic_code=e.item_code and a.code=e.unit_code and e.doc_date between '2025-01-01' and 'NOW()' limit 1)\n"
                    + " *(select stand_value from ic_trans_detail e where a.ic_code=e.item_code and a.code=e.unit_code limit 1)),0) as sum_sale,\n"
                    + " coalesce((select status from ar_item_by_customer where ic_code=b.code and ar_code='" + strCustCode + "' limit 1),0) as favorite_item,0 as price,\n"
                    + " c.start_sale_wh,c.start_sale_shelf,a.stand_value,a.divide_value,a.ratio\n"
                    + " from ic_unit_use a\n"
                    + " left join ic_inventory b on a.ic_code=b.code\n"
                    + " left join ic_inventory_detail c on a.ic_code=c.ic_code\n"
                    + " where a.ic_code in ('" + strItemCode + "')\n"
                    + " order by a.ic_code,ratio";
            System.out.println(__strQUERY1);
            Statement __stmt1;
            ResultSet __rs1;

            __stmt1 = __conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            __rs1 = __stmt1.executeQuery(__strQUERY1);

            JSONArray __jsonArr = new JSONArray();
            while (__rs1.next()) {

                JSONObject obj = new JSONObject();
                obj.put("barcode", "");
                obj.put("item_type", __rs1.getString("item_type"));
                obj.put("item_code", __rs1.getString("ic_code"));
                obj.put("item_name", __rs1.getString("item_name"));
                obj.put("unit_code", __rs1.getString("unit_code"));
                obj.put("balance_qty", __rs1.getString("balance_qty"));
                obj.put("sold_out", __rs1.getString("sold_out"));
                obj.put("sum_sale", __rs1.getString("sum_sale"));
                obj.put("wh_code", __rs1.getString("start_sale_wh"));
                obj.put("shelf_code", __rs1.getString("start_sale_shelf"));
                obj.put("stand_value", __rs1.getString("stand_value"));
                obj.put("divide_value", __rs1.getString("divide_value"));
                obj.put("ratio", __rs1.getString("ratio"));
                obj.put("favorite_item", __rs1.getString("favorite_item"));
                obj.put("price", "0");
                obj.put("is_return", __rs1.getString("is_return"));
                obj.put("description", __rs1.getString("description"));
                obj.put("promotion", new JSONArray());
                JSONObject prices = getProductPriceLocal(__rs1.getString("ic_code"), __rs1.getString("unit_code"), "1", strCustCode);

                JSONArray pricesArr = prices.optJSONArray("data");
                if (pricesArr != null && pricesArr.length() > 0) {
                    JSONObject priceObj = pricesArr.optJSONObject(0);

                    obj.put("price", priceObj != null ? priceObj.optString("price", "0") : "0");

                    if (priceObj != null) {
                        String type = priceObj.optString("type", "0");

                        obj.put("type", type);

                        if (type.equals("3") || type.equals("2") || type.equals("1")) {
                            String mode = priceObj.optString("mode", "0");

                            String price_type = priceObj.optString("roworder", "0");
                            String _moreWhere = "";
                            if (price_type.equals("3")) {
                                _moreWhere = " and cust_code = '" + strCustCode + "'";
                            }
                            if (price_type.equals("4")) {
                                _moreWhere = " and cust_group_1=(SELECT ar_customer_detail.group_main FROM ar_customer_detail WHERE ar_customer_detail.ar_code='" + strCustCode + "') ";
                            }
                            obj.put("mode", mode);
                            obj.put("price_type", price_type);
                            String _queryPro = "select line_number,sale_price2 as price,from_qty,to_qty,unit_code,coalesce((select name_1 from ic_unit where code = unit_code),unit_code) as unit_name,from_date,to_date from ic_inventory_price where ic_code = '" + __rs1.getString("ic_code") + "' and unit_code = '" + __rs1.getString("unit_code") + "' "
                                    + "and from_date <= 'now()' and to_date >= 'now()' and price_mode = " + mode + "  and price_type = " + price_type + _moreWhere + "   order by line_number desc";
                            Statement __stmtPro;
                            ResultSet __rsPro;

                            __stmtPro = __conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
                            __rsPro = __stmtPro.executeQuery(_queryPro);
                            JSONArray __jsonArrPro = new JSONArray();
                            int linenumber = 1;
                            while (__rsPro.next()) {
                                JSONObject objPro = new JSONObject();
                                objPro.put("from_qty", __rsPro.getString("from_qty"));
                                objPro.put("to_qty", __rsPro.getString("to_qty"));
                                objPro.put("unit_name", __rsPro.getString("unit_name"));
                                objPro.put("price", __rsPro.getString("price"));
                                objPro.put("line_number", linenumber);
                                __jsonArrPro.put(objPro);
                                linenumber++;
                            }
                            obj.put("promotion", __jsonArrPro);
                            __stmtPro.close();
                            __rsPro.close();
                        }
                    }
                } else {
                    obj.put("price", "0");
                }

                if (!obj.get("price").toString().equals("0")) {
                    __jsonArr.put(obj);
                }

            }
            __rs1.close();
            __stmt1.close();
            __conn.close();
            __objResponse.put("success", true);
            __objResponse.put("data", __jsonArr);

        } catch (Exception ex) {
            return Response.status(400).entity("{ERROR: " + ex.getMessage() + "}").build();
        }
        return Response.ok(String.valueOf(__objResponse), MediaType.APPLICATION_JSON).build();
    }

    @GET
    @Path("/validatecartstock")
    @Produces(MediaType.APPLICATION_JSON)
    public Response validateCartStock(@QueryParam("cust_code") String custCode) {

        JSONObject res = new JSONObject();
        res.put("success", false);

        JSONArray stockIssues = new JSONArray();
        boolean isValid = true;

        if (custCode == null || custCode.trim().isEmpty()) {
            return Response.status(400)
                    .entity(new JSONObject().put("error", "cust_code is required").toString())
                    .build();
        }

        String sql
                = "WITH cart AS ( "
                + "   SELECT "
                + "       c.item_code, "
                + "       c.item_name, "
                + "       c.unit_code, "
                + "       COALESCE(i.item_type, 0) AS item_type, "
                + "       SUM(c.qty) AS qty_in_cart "
                + "   FROM ws_cart_order_temp c "
                + "   LEFT JOIN ic_inventory i ON i.code = c.item_code "
                + "   WHERE c.cust_code = ? "
                + "   GROUP BY c.item_code, c.item_name, c.unit_code, COALESCE(i.item_type, 0) "
                + "), "
                + /* ===== normal item codes (อาจเป็น NULL ถ้าไม่มี) ===== */ "normal_codes AS ( "
                + "   SELECT string_agg(item_code, ',') AS codes "
                + "   FROM cart "
                + "   WHERE item_type <> 3 "
                + "), "
                + /* ===== NORMAL ITEM STOCK: เรียก function เฉพาะเมื่อ codes มีค่า ===== */ "normal_stock AS ( "
                + "   SELECT s.ic_code, SUM(s.balance_qty) AS balance_qty "
                + "   FROM (SELECT codes FROM normal_codes WHERE codes IS NOT NULL AND codes <> '') nc "
                + "   CROSS JOIN LATERAL sml_ic_function_stock_balance_warehouse_location( "
                + "       current_date, nc.codes, 'MMA01', '' "
                + "   ) s "
                + "   GROUP BY s.ic_code "
                + "), "
                + /* ===== SET DETAIL ===== */ "set_detail AS ( "
                + "   SELECT d.ic_set_code, d.ic_code, d.qty "
                + "   FROM ic_inventory_set_detail d "
                + "   WHERE d.ic_set_code IN (SELECT item_code FROM cart WHERE item_type = 3) "
                + "), "
                + /* ===== SET COMPONENT STOCK (คง row ไว้แม้ balance เป็น 0) ===== */ "set_component_stock AS ( "
                + "   SELECT "
                + "       d.ic_set_code, "
                + "       d.ic_code, "
                + "       d.qty, "
                + "       SUM(COALESCE(f.balance_qty, 0)) AS sum_balance_qty "
                + "   FROM set_detail d "
                + "   LEFT JOIN LATERAL ( "
                + "       SELECT balance_qty "
                + "       FROM sml_ic_function_stock_balance_warehouse_location( "
                + "           current_date, d.ic_code, 'MMA01', '' "
                + "       ) "
                + "   ) f ON TRUE "
                + "   GROUP BY d.ic_set_code, d.ic_code, d.qty "
                + "), "
                + /* ===== SET FINAL STOCK ===== */ "set_stock AS ( "
                + "   SELECT "
                + "       ic_set_code, "
                + "       MIN(TRUNC(sum_balance_qty / NULLIF(qty, 0))) AS balance_qty "
                + "   FROM set_component_stock "
                + "   GROUP BY ic_set_code "
                + ") "
                + /* ===== FINAL ===== */ "SELECT "
                + "   c.item_code, "
                + "   c.item_name, "
                + "   c.qty_in_cart, "
                + "   c.item_type, "
                + "   CASE "
                + "       WHEN c.item_type = 3 THEN COALESCE(ss.balance_qty, 0) "
                + "       ELSE COALESCE(TRUNC(COALESCE(ns.balance_qty, 0) / COALESCE(NULLIF(u.ratio, 0), 1)), 0) "
                + "   END AS balance_qty "
                + "FROM cart c "
                + "LEFT JOIN normal_stock ns ON ns.ic_code = c.item_code "
                + "LEFT JOIN set_stock ss ON ss.ic_set_code = c.item_code "
                + "LEFT JOIN ic_unit_use u "
                + "       ON u.ic_code = c.item_code "
                + "      AND u.code = c.unit_code ";

        try (Connection conn = new _routine()._connect("wawa2", _global.FILE_CONFIG("DATA"));
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, custCode);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {

                    // qty_in_cart เป็น SUM(numeric) แนะนำอ่านเป็น BigDecimal แล้วเทียบแบบ BigDecimal จะชัวร์กว่า
                    // แต่ถ้าของคุณใช้จำนวนเต็มตลอด ใช้ int ได้
                    int qtyInCart = rs.getBigDecimal("qty_in_cart").intValue();
                    int balanceQty = rs.getBigDecimal("balance_qty").intValue();

                    if (balanceQty <= 0 || qtyInCart > balanceQty) {

                        JSONObject issue = new JSONObject();
                        issue.put("item_code", rs.getString("item_code"));
                        issue.put("item_name", rs.getString("item_name"));
                        issue.put("qty_in_cart", qtyInCart);
                        issue.put("balance_qty", balanceQty);

                        issue.put("issue_type", (balanceQty <= 0) ? "out_of_stock" : "exceeding");

                        stockIssues.put(issue);
                        isValid = false;
                    }
                }
            }

            res.put("success", true);
            res.put("is_valid", isValid);
            res.put("stock_issues", stockIssues);

            return Response.ok(res.toString(), MediaType.APPLICATION_JSON).build();

        } catch (Exception e) {
            return Response.status(500)
                    .entity(new JSONObject().put("error", e.getMessage()).toString())
                    .build();
        }
    }

    @GET
    @Path("/getProductSetDetail")
    public Response getProductSetDetail(
            @QueryParam("cust_code") String strCustCode,
            @QueryParam("item_code") String strItemCode
    ) {
        String strProvider = "DATA";
        String strDatabaseName = "wawa2";

        JSONObject __objResponse = new JSONObject();
        __objResponse.put("success", false);

        Connection __conn = null;
        Statement __stmt = null;
        ResultSet __rs = null;

        try {
            _routine __routine = new _routine();
            __conn = __routine._connect(
                    strDatabaseName,
                    _global.FILE_CONFIG(strProvider)
            );

            String __strQUERY
                    = "with set_detail as ( \n"
                    + "    select ic_set_code, ic_code, qty \n"
                    + "    from ic_inventory_set_detail \n"
                    + "    where ic_set_code = '" + strItemCode + "' \n"
                    + "), \n"
                    + "balance_stock as ( \n"
                    + "    select \n"
                    + "        d.ic_set_code, \n"
                    + "        d.ic_code, \n"
                    + "        d.qty, \n"
                    + "        sum(f.balance_qty) as sum_balance_qty \n"
                    + "    from set_detail d \n"
                    + "    left join lateral ( \n"
                    + "        select balance_qty \n"
                    + "        from sml_ic_function_stock_balance_warehouse_location( \n"
                    + "             'NOW()', d.ic_code, 'MMA01', '' \n"
                    + "        ) \n"
                    + "    ) f on true \n"
                    + "    where f.balance_qty > 0 \n"
                    + "    group by d.ic_set_code, d.ic_code, d.qty \n"
                    + "), \n"
                    + "set_stock as ( \n"
                    + "    select \n"
                    + "        ic_set_code, \n"
                    + "        min(trunc(sum_balance_qty / qty, 0)) as set_balance_qty \n"
                    + "    from balance_stock \n"
                    + "    group by ic_set_code \n"
                    + "), \n"
                    + "set_price as ( \n"
                    + "    select ic_set_code, sum(sum_amount) as set_price \n"
                    + "    from ic_inventory_set_detail \n"
                    + "    where ic_set_code = '" + strItemCode + "' \n"
                    + "    group by ic_set_code \n"
                    + ") \n"
                    + "select \n"
                    + "    i.code as ic_code,i.item_type, \n"
                    + "    i.name_1 as item_name, \n"
                    + "    u.code as unit_code, \n"
                    + "    case when coalesce(i.item_grade,'') = upper('r') then '1' else '0' end as is_return, \n"
                    + "    coalesce(i.description,'') as description, \n"
                    + "    coalesce(ss.set_balance_qty,0) as balance_qty, \n"
                    + "    case \n"
                    + "        when coalesce(ss.set_balance_qty,0) <= round(coalesce(d.minimum_qty,0)) \n"
                    + "        then '1' else '0' \n"
                    + "    end as sold_out, \n"
                    + "    0 as sum_sale, \n"
                    + "    coalesce(f.status,0) as favorite_item, \n"
                    + "    coalesce(sp.set_price,0) as price, \n"
                    + "    d.start_sale_wh, \n"
                    + "    d.start_sale_shelf, \n"
                    + "    u.stand_value, \n"
                    + "    u.divide_value, \n"
                    + "    u.ratio \n"
                    + "from ic_inventory i \n"
                    + "left join ic_unit_use u \n"
                    + "       on i.code = u.ic_code \n"
                    + "left join ic_inventory_detail d \n"
                    + "       on i.code = d.ic_code \n"
                    + "left join set_stock ss \n"
                    + "       on i.code = ss.ic_set_code \n"
                    + "left join set_price sp \n"
                    + "       on i.code = sp.ic_set_code \n"
                    + "left join ar_item_by_customer f \n"
                    + "       on f.ic_code = i.code \n"
                    + "      and f.ar_code = '" + strCustCode + "' \n"
                    + "where i.code = '" + strItemCode + "' \n"
                    + "order by u.ratio";

            System.out.println(__strQUERY);

            __stmt = __conn.createStatement(
                    ResultSet.TYPE_SCROLL_INSENSITIVE,
                    ResultSet.CONCUR_READ_ONLY
            );
            __rs = __stmt.executeQuery(__strQUERY);

            JSONArray __jsonArr = new JSONArray();

            while (__rs.next()) {
                JSONObject obj = new JSONObject();
                obj.put("barcode", "");
                obj.put("item_type", __rs.getString("item_type"));
                obj.put("item_code", __rs.getString("ic_code"));
                obj.put("item_name", __rs.getString("item_name"));
                obj.put("unit_code", __rs.getString("unit_code"));
                obj.put("balance_qty", __rs.getInt("balance_qty"));
                obj.put("sold_out", __rs.getString("sold_out"));
                obj.put("sum_sale", __rs.getInt("sum_sale"));
                obj.put("wh_code", __rs.getString("start_sale_wh"));
                obj.put("shelf_code", __rs.getString("start_sale_shelf"));
                obj.put("stand_value", __rs.getBigDecimal("stand_value"));
                obj.put("divide_value", __rs.getBigDecimal("divide_value"));
                obj.put("ratio", __rs.getBigDecimal("ratio"));
                obj.put("favorite_item", __rs.getString("favorite_item"));
                obj.put("price", __rs.getBigDecimal("price"));
                obj.put("is_return", __rs.getString("is_return"));
                obj.put("description", __rs.getString("description"));
                obj.put("promotion", new JSONArray());

                __jsonArr.put(obj);
            }

            __objResponse.put("success", true);
            __objResponse.put("data", __jsonArr);

        } catch (Exception ex) {
            return Response.status(400)
                    .entity("{\"error\":\"" + ex.getMessage() + "\"}")
                    .build();
        } finally {
            try {
                if (__rs != null) {
                    __rs.close();
                }
            } catch (Exception e) {
            }
            try {
                if (__stmt != null) {
                    __stmt.close();
                }
            } catch (Exception e) {
            }
            try {
                if (__conn != null) {
                    __conn.close();
                }
            } catch (Exception e) {
            }
        }

        return Response.ok(
                String.valueOf(__objResponse),
                MediaType.APPLICATION_JSON
        ).build();
    }

    @GET
    @Path("/getProductSetItem")
    public Response getProductSetItem(
            @QueryParam("item_code") String strSetCode
    ) {
        JSONObject res = new JSONObject();
        res.put("success", false);

        String strProvider = "DATA";
        String strDatabaseName = "wawa2";

        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            _routine __routine = new _routine();
            conn = __routine._connect(
                    strDatabaseName,
                    _global.FILE_CONFIG(strProvider)
            );

            String sql
                    = "with set_detail as ( "
                    + "    select d.ic_set_code, d.ic_code, d.unit_code, d.qty, "
                    + "           d.price, d.sum_amount, d.barcode, d.price_ratio "
                    + "    from ic_inventory_set_detail d "
                    + "    where d.ic_set_code = '" + strSetCode + "' "
                    + "), "
                    + "balance_stock as ( "
                    + "    select s.ic_code, sum(f.balance_qty) as sum_balance_qty "
                    + "    from set_detail s "
                    + "    left join lateral ( "
                    + "        select balance_qty "
                    + "        from sml_ic_function_stock_balance_warehouse_location( "
                    + "             'NOW()', s.ic_code, 'MMA01', '' "
                    + "        ) "
                    + "    ) f on true "
                    + "    where f.balance_qty > 0 "
                    + "    group by s.ic_code "
                    + ") "
                    + "select "
                    + "    s.ic_set_code, "
                    + "    s.ic_code, "
                    + "    i.name_1 as item_name, "
                    + "    s.unit_code, "
                    + "    s.qty, "
                    + "    coalesce(b.sum_balance_qty,0) as balance_qty, "
                    + "    s.price, "
                    + "    s.sum_amount, "
                    + "    s.barcode, "
                    + "    s.price_ratio, "
                    + "    icu.stand_value, "
                    + "    icu.divide_value "
                    + "from set_detail s "
                    + "left join ic_inventory i "
                    + "       on s.ic_code = i.code "
                    + "left join balance_stock b "
                    + "       on s.ic_code = b.ic_code "
                    + "left join ic_unit_use icu "
                    + "       on icu.ic_code = s.ic_code "
                    + "      and icu.code = s.unit_code "
                    + "order by s.ic_code";

            stmt = conn.createStatement();
            rs = stmt.executeQuery(sql);

            JSONArray arr = new JSONArray();

            while (rs.next()) {
                JSONObject o = new JSONObject();

                o.put("item_code", rs.getString("ic_code"));
                o.put("item_name", rs.getString("item_name"));
                o.put("unit_code", rs.getString("unit_code"));
                o.put("qty", rs.getBigDecimal("qty"));
                o.put("balance_qty", rs.getInt("balance_qty"));

                o.put("price", rs.getBigDecimal("price"));
                o.put("sum_amount", rs.getBigDecimal("sum_amount"));
                o.put("barcode", rs.getString("barcode"));
                o.put("price_ratio", rs.getBigDecimal("price_ratio"));

                // 🔹 เพิ่มใหม่
                o.put("stand_value", rs.getBigDecimal("stand_value"));
                o.put("divide_value", rs.getBigDecimal("divide_value"));

                arr.put(o);
            }

            res.put("success", true);
            res.put("data", arr);

        } catch (Exception e) {
            return Response.status(400)
                    .entity("{\"error\":\"" + e.getMessage() + "\"}")
                    .build();
        } finally {
            try {
                if (rs != null) {
                    rs.close();
                }
            } catch (Exception e) {
            }
            try {
                if (stmt != null) {
                    stmt.close();
                }
            } catch (Exception e) {
            }
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (Exception e) {
            }
        }

        return Response.ok(res.toString(), MediaType.APPLICATION_JSON).build();
    }

    @GET
    @Path("/getProductBalancePrice")
    public Response getProductBalancePrice(
            @QueryParam("item_code") String strItemCode,
            @QueryParam("unit_code") String strUnit,
            @QueryParam("cust_code") String strCust
    ) {
        String strProvider = "DATA";
        String strDatabaseName = "wawa2";
        JSONObject __objResponse = new JSONObject();
        __objResponse.put("success", false);
        try {
            _routine __routine = new _routine();
            Connection __conn = __routine._connect(strDatabaseName, _global.FILE_CONFIG(strProvider));

            String strVatRate = "7";

            String __strQUERY1 = "select a.ic_code,a.barcode,b.name_1 as item_name,a.unit_code,\n"
                    + "(((coalesce((select max(balance_qty) from sml_ic_function_stock_balance_warehouse_location('NOW()',a.ic_code, 'MMA01', '') where ic_unit_code = a.unit_code ),0)/((select unit_standard_stand_value from ic_inventory where code=a.ic_code)/(select unit_standard_divide_value from ic_inventory where code=a.ic_code))))-(select accrued_out_qty from ic_inventory where code=a.ic_code)) as sum_balance_qty\n"
                    + ",coalesce((select max(balance_qty) from sml_ic_function_stock_balance_warehouse_location('NOW()',a.ic_code, 'MMA01', '')),0) as balance_qty,\n"
                    + "(Case when (coalesce((select max(balance_qty) from sml_ic_function_stock_balance_warehouse_location('NOW()',a.ic_code, 'MMA01', '') where ic_unit_code = a.unit_code limit 1),0)/((select unit_standard_stand_value from ic_inventory where code=a.ic_code)/(select unit_standard_divide_value from ic_inventory where code=a.ic_code))) <= ROUND((coalesce(c.maximum_qty,0)*5)/100) then '1' else '0' end)as sold_out\n"
                    + ",coalesce(((select sum(qty) from ic_trans_detail where a.ic_code=item_code and a.unit_code=unit_code and doc_date between '2025-01-01' and 'NOW()')\n"
                    + "*(select stand_value from ic_trans_detail where a.ic_code=item_code and a.unit_code=unit_code limit 1)),0) as sum_sale,\n"
                    + "coalesce((select status from ar_item_by_customer where ic_code=a.ic_code and ar_code='" + strCust + "' limit 1),0) as favorite_item,"
                    + "c.start_sale_wh,c.start_sale_shelf, \n"
                    + "0 as price,icu.stand_value,icu.divide_value,icu.ratio \n"
                    + "from ic_inventory_barcode a left join ic_inventory b on a.ic_code=b.code\n"
                    + "left join ic_inventory_detail c on a.ic_code=c.ic_code left join ic_unit_use icu on icu.code = a.unit_code and icu.ic_code = a.ic_code where a.ic_code = '" + strItemCode + "' and a.unit_code = '" + strUnit + "' ";

            Statement __stmt1;
            ResultSet __rs1;

            __stmt1 = __conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            __rs1 = __stmt1.executeQuery(__strQUERY1);

            JSONArray __jsonArr = new JSONArray();
            while (__rs1.next()) {

                JSONObject obj = new JSONObject();
                obj.put("barcode", __rs1.getString("barcode"));
                obj.put("item_code", __rs1.getString("ic_code"));
                obj.put("item_name", __rs1.getString("item_name"));
                obj.put("unit_code", __rs1.getString("unit_code"));
                obj.put("balance_qty", __rs1.getString("balance_qty"));
                obj.put("sold_out", __rs1.getString("sold_out"));
                obj.put("sum_sale", __rs1.getString("sum_sale"));
                obj.put("wh_code", __rs1.getString("start_sale_wh"));
                obj.put("shelf_code", __rs1.getString("start_sale_shelf"));
                obj.put("stand_value", __rs1.getString("stand_value"));
                obj.put("divide_value", __rs1.getString("divide_value"));
                obj.put("ratio", __rs1.getString("ratio"));
                obj.put("favorite_item", __rs1.getString("favorite_item"));
                obj.put("price", 0);
                JSONObject prices = getProductPriceLocal(__rs1.getString("ic_code"), __rs1.getString("unit_code"), "1", strCust);

                JSONArray pricesArr = prices.optJSONArray("data");
                if (pricesArr != null && pricesArr.length() > 0) {
                    JSONObject priceObj = pricesArr.optJSONObject(0);
                    obj.put("price", priceObj != null ? priceObj.optString("price", "0") : "0");
                } else {
                    obj.put("price", "0");
                }

                __jsonArr.put(obj);

            }
            __rs1.close();
            __stmt1.close();
            __conn.close();
            __objResponse.put("success", true);
            __objResponse.put("data", __jsonArr);

        } catch (Exception ex) {
            return Response.status(400).entity("{ERROR: " + ex.getMessage() + "}").build();
        }
        return Response.ok(String.valueOf(__objResponse), MediaType.APPLICATION_JSON).build();
    }

    @GET
    @Path("/getCategoryList")
    public Response getCategoryList() {
        String strProvider = "DATA";
        String strDatabaseName = "wawa2";
        JSONObject __objResponse = new JSONObject();
        __objResponse.put("success", false);
        try {
            _routine __routine = new _routine();
            Connection __conn = __routine._connect(strDatabaseName, _global.FILE_CONFIG(strProvider));

            String __strQUERY1 = "select code,name_1 from ic_category ";

            Statement __stmt1;
            ResultSet __rs1;

            __stmt1 = __conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            __rs1 = __stmt1.executeQuery(__strQUERY1);

            JSONArray __jsonArr = new JSONArray();
            while (__rs1.next()) {

                JSONObject obj = new JSONObject();
                obj.put("code", __rs1.getString("code"));
                obj.put("name", __rs1.getString("name_1"));
                __jsonArr.put(obj);

            }
            __rs1.close();
            __stmt1.close();
            __conn.close();
            __objResponse.put("success", true);
            __objResponse.put("data", __jsonArr);

        } catch (Exception ex) {
            return Response.status(400).entity("{ERROR: " + ex.getMessage() + "}").build();
        }
        return Response.ok(String.valueOf(__objResponse), MediaType.APPLICATION_JSON).build();
    }

    @GET
    @Path("/deleteItem")
    public Response deleteItem(@QueryParam("guid_code") String strGuidCode, @QueryParam("cust_code") String strCustCode) {
        String strProvider = "DATA";
        String strDatabaseName = "wawa2";
        JSONObject __objResponse = new JSONObject();
        __objResponse.put("success", false);
        try {
            _routine __routine = new _routine();
            Connection __conn = __routine._connect(strDatabaseName, _global.FILE_CONFIG(strProvider));
            String where = "";

            String __strQUERY1 = "delete from ws_cart_order_temp where guid_code = '" + strGuidCode + "' and cust_code = '" + strCustCode + "' ";

            System.out.println("" + __strQUERY1);
            Statement __stmtz;
            __stmtz = __conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            __stmtz.executeUpdate(__strQUERY1);
            __stmtz.close();
            __conn.close();
            __objResponse.put("success", true);

        } catch (Exception ex) {
            return Response.status(400).entity("{ERROR: " + ex.getMessage() + "}").build();
        }
        return Response.ok(String.valueOf(__objResponse), MediaType.APPLICATION_JSON).build();
    }

    @GET
    @Path("/deleteAllItems")
    public Response deleteAllItems(@QueryParam("cust_code") String strCustCode) {
        String strProvider = "DATA";
        String strDatabaseName = "wawa2";
        JSONObject __objResponse = new JSONObject();
        __objResponse.put("success", false);
        try {
            _routine __routine = new _routine();
            Connection __conn = __routine._connect(strDatabaseName, _global.FILE_CONFIG(strProvider));
            String where = "";

            String __strQUERY1 = "delete from ws_cart_order_temp where cust_code = '" + strCustCode + "'";

            System.out.println("" + __strQUERY1);
            Statement __stmtz;
            __stmtz = __conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            __stmtz.executeUpdate(__strQUERY1);
            __stmtz.close();
            __conn.close();
            __objResponse.put("success", true);

        } catch (Exception ex) {
            return Response.status(400).entity("{ERROR: " + ex.getMessage() + "}").build();
        }
        return Response.ok(String.valueOf(__objResponse), MediaType.APPLICATION_JSON).build();
    }

    @GET
    @Path("/getCustomerCredit")
    public Response getCustomerCredit(@QueryParam("cust_code") String strCustCode) {
        String strProvider = "DATA";
        String strDatabaseName = "wawa2";
        JSONObject __objResponse = new JSONObject();
        __objResponse.put("success", false);
        try {
            _routine __routine = new _routine();
            Connection __conn = __routine._connect(strDatabaseName, _global.FILE_CONFIG(strProvider));
            String where = "";

            String __strQUERY1 = "	SELECT \n"
                    + "	    c.code      AS user_code,\n"
                    + "	    c.name_1    AS user_name,\n"
                    + "	    COALESCE(c.address,   '') AS address,\n"
                    + "	    COALESCE(c.telephone, '') AS telephone,\n"
                    + "	    COALESCE(c.website,   '') AS website,\n"
                    + "	    COALESCE(d.logistic_area, '') AS logistic_area,\n"
                    + "	    COALESCE(d.credit_day,    0)  AS credit_day,\n"
                    + "	    (now() + COALESCE(d.credit_day, 0) * INTERVAL '1 day')::date AS credit_date,\n"
                    + "	    COALESCE(d.group_main, '') AS group_main "
                    + "	 "
                    + "	FROM ar_customer c\n"
                    + "	LEFT JOIN ar_customer_detail d\n"
                    + "	       ON d.ar_code = c.code "
                    + " where c.code = '" + strCustCode + "' "
                    + "	LIMIT 1;";

            Statement __stmt1;
            ResultSet __rs1;

            __stmt1 = __conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            __rs1 = __stmt1.executeQuery(__strQUERY1);

            JSONObject obj = new JSONObject();
            while (__rs1.next()) {

                obj.put("code", __rs1.getString("user_code"));
                obj.put("name", __rs1.getString("user_name"));
                obj.put("credit_day", __rs1.getString("credit_day"));
                obj.put("credit_date", __rs1.getString("credit_date"));
            }
            __rs1.close();
            __stmt1.close();
            __conn.close();
            __objResponse.put("success", true);
            __objResponse.put("data", obj);

        } catch (Exception ex) {
            return Response.status(400).entity("{ERROR: " + ex.getMessage() + "}").build();
        }
        return Response.ok(String.valueOf(__objResponse), MediaType.APPLICATION_JSON).build();
    }

    @GET
    @Path("/getCustomerList")
    public Response getCustomerList(@QueryParam("search") String strCustCode) {
        String strProvider = "DATA";
        String strDatabaseName = "wawa2";
        JSONObject __objResponse = new JSONObject();
        __objResponse.put("success", false);
        try {
            _routine __routine = new _routine();
            Connection __conn = __routine._connect(strDatabaseName, _global.FILE_CONFIG(strProvider));
            String where = "";
            if (!strCustCode.equals("")) {
                where += " and ( code like '%" + strCustCode + "%'  or name_1 like '%" + strCustCode + "%') ";
            }
            String __strQUERY1 = "SELECT code as user_code,name_1 as user_name,address,telephone,coalesce((select tax_id from ar_customer_detail where ar_code = code),'') as tax_id FROM ar_customer where 1=1 " + where + " limit 50";

            Statement __stmt1;
            ResultSet __rs1;

            __stmt1 = __conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            __rs1 = __stmt1.executeQuery(__strQUERY1);

            JSONArray __jsonArr = new JSONArray();
            while (__rs1.next()) {

                JSONObject obj = new JSONObject();
                obj.put("code", __rs1.getString("user_code"));
                obj.put("name", __rs1.getString("user_name"));
                obj.put("address", __rs1.getString("address"));
                obj.put("telephone", __rs1.getString("telephone"));
                obj.put("tax_id", __rs1.getString("tax_id"));
                __jsonArr.put(obj);

            }
            __rs1.close();
            __stmt1.close();
            __conn.close();
            __objResponse.put("success", true);
            __objResponse.put("data", __jsonArr);

        } catch (Exception ex) {
            return Response.status(400).entity("{ERROR: " + ex.getMessage() + "}").build();
        }
        return Response.ok(String.valueOf(__objResponse), MediaType.APPLICATION_JSON).build();
    }

    @GET
    @Path("/getEmployeeList")
    public Response getEmployeeList(@QueryParam("search") String strCustCode) {
        String strProvider = "DATA";
        String strDatabaseName = "wawa2";
        JSONObject __objResponse = new JSONObject();
        __objResponse.put("success", false);
        try {
            _routine __routine = new _routine();
            Connection __conn = __routine._connect(strDatabaseName, _global.FILE_CONFIG(strProvider));
            String where = "";
            if (!strCustCode.equals("")) {
                where += " and ( code like '%" + strCustCode + "%'  or name_1 like '%" + strCustCode + "%') ";
            }
            String __strQUERY1 = "SELECT code,name_1 as name FROM erp_user  where name_2='o' " + where + " limit 50";

            Statement __stmt1;
            ResultSet __rs1;

            __stmt1 = __conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            __rs1 = __stmt1.executeQuery(__strQUERY1);

            JSONArray __jsonArr = new JSONArray();
            while (__rs1.next()) {

                JSONObject obj = new JSONObject();
                obj.put("code", __rs1.getString("code"));
                obj.put("name", __rs1.getString("name"));

                __jsonArr.put(obj);

            }
            __rs1.close();
            __stmt1.close();
            __conn.close();
            __objResponse.put("success", true);
            __objResponse.put("data", __jsonArr);

        } catch (Exception ex) {
            return Response.status(400).entity("{ERROR: " + ex.getMessage() + "}").build();
        }
        return Response.ok(String.valueOf(__objResponse), MediaType.APPLICATION_JSON).build();
    }

    @GET
    @Path("/getCustomerCRM")
    public Response getCustomerCRM(@QueryParam("search") String strCustCode,
            @QueryParam("limit") @DefaultValue("50") int limit,
            @QueryParam("offset") @DefaultValue("0") int offset) {
        String strProvider = "DATA";
        String strDatabaseName = "wawa2";
        JSONObject __objResponse = new JSONObject();
        __objResponse.put("success", false);
        try {
            _routine __routine = new _routine();
            Connection __conn = __routine._connect(strDatabaseName, _global.FILE_CONFIG(strProvider));

            String where = "";
            if (strCustCode != null && !strCustCode.trim().equals("")) {
                where += " and ( code like '%" + strCustCode + "%'  or name_1 like '%" + strCustCode + "%') ";
            }

            // Step 1: Get total count
            String countQuery = "SELECT COUNT(*) as total FROM ar_customer WHERE 1=1 " + where;
            Statement countStmt = __conn.createStatement();
            ResultSet countRs = countStmt.executeQuery(countQuery);

            int total = 0;
            if (countRs.next()) {
                total = countRs.getInt("total");
            }
            countRs.close();
            countStmt.close();

            // Step 2: Get paginated data
            String __strQUERY1 = "SELECT code as user_code,name_1 as user_name,coalesce(address,'') as address,coalesce(telephone,'') as telephone,coalesce(website,'') as website,"
                    + "coalesce((select logistic_area from ar_customer_detail where ar_code = code),'') as logistic_area, "
                    + "coalesce((select group_main from ar_customer_detail where ar_code = code),'') as group_main "
                    + "FROM ar_customer where 1=1 " + where
                    + " limit " + limit + " offset " + offset;

            Statement __stmt1 = __conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            ResultSet __rs1 = __stmt1.executeQuery(__strQUERY1);

            JSONArray __jsonArr = new JSONArray();
            while (__rs1.next()) {
                JSONObject obj = new JSONObject();
                obj.put("code", __rs1.getString("user_code"));
                obj.put("name", __rs1.getString("user_name"));
                obj.put("address", __rs1.getString("address"));
                obj.put("telephone", __rs1.getString("telephone"));
                obj.put("logistic_area", __rs1.getString("logistic_area"));
                obj.put("gps", __rs1.getString("website"));
                obj.put("group_main", __rs1.getString("group_main"));
                __jsonArr.put(obj);
            }

            __rs1.close();
            __stmt1.close();
            __conn.close();

            int currentPage = (offset / limit) + 1;
            int totalPages = (int) Math.ceil((double) total / limit);

            JSONObject pagination = new JSONObject();
            pagination.put("total", total);
            pagination.put("limit", limit);
            pagination.put("offset", offset);
            pagination.put("current_page", currentPage);
            pagination.put("total_page", totalPages);

            __objResponse.put("success", true);
            __objResponse.put("data", __jsonArr);
            __objResponse.put("pagination", pagination);

        } catch (Exception ex) {
            return Response.status(400).entity("{ERROR: " + ex.getMessage() + "}").build();
        }
        return Response.ok(String.valueOf(__objResponse), MediaType.APPLICATION_JSON).build();
    }

    @GET
    @Path("/getEmployeeCRM")
    public Response getEmployeeCRM(@QueryParam("search") String strCustCode,
            @QueryParam("limit") @DefaultValue("50") int limit,
            @QueryParam("offset") @DefaultValue("0") int offset) {
        String strProvider = "DATA";
        String strDatabaseName = "wawa2";
        JSONObject __objResponse = new JSONObject();
        __objResponse.put("success", false);
        try {
            _routine __routine = new _routine();
            Connection __conn = __routine._connect(strDatabaseName, _global.FILE_CONFIG(strProvider));
            String where = "";
            if (strCustCode != null && !strCustCode.trim().equals("")) {
                where += " and ( code like '%" + strCustCode + "%'  or name_1 like '%" + strCustCode + "%') ";
            }

            String __strQUERY1 = "SELECT code,name_1 as name FROM erp_user "
                    + "where name_2='o' " + where
                    + " limit " + limit + " offset " + offset;

            Statement __stmt1 = __conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            ResultSet __rs1 = __stmt1.executeQuery(__strQUERY1);

            JSONArray __jsonArr = new JSONArray();
            while (__rs1.next()) {
                JSONObject obj = new JSONObject();
                obj.put("code", __rs1.getString("code"));
                obj.put("name", __rs1.getString("name"));
                __jsonArr.put(obj);
            }

            __rs1.close();
            __stmt1.close();
            __conn.close();

            __objResponse.put("success", true);
            __objResponse.put("data", __jsonArr);

        } catch (Exception ex) {
            return Response.status(400).entity("{ERROR: " + ex.getMessage() + "}").build();
        }
        return Response.ok(String.valueOf(__objResponse), MediaType.APPLICATION_JSON).build();
    }

    @GET
    @Path("/getCompanyProfile")
    public Response getCompanyProfile() {
        String strProvider = "DATA";
        String strDatabaseName = "wawa2";
        JSONObject __objResponse = new JSONObject();
        __objResponse.put("success", false);
        try {
            _routine __routine = new _routine();
            Connection __conn = __routine._connect(strDatabaseName, _global.FILE_CONFIG(strProvider));
            String where = "";

            String __strQUERY1 = "select company_name_1,address_1,telephone_number from erp_company_profile limit 1";

            Statement __stmt1;
            ResultSet __rs1;

            __stmt1 = __conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            __rs1 = __stmt1.executeQuery(__strQUERY1);

            JSONArray __jsonArr = new JSONArray();
            while (__rs1.next()) {

                JSONObject obj = new JSONObject();
                obj.put("company_name", __rs1.getString("company_name_1"));
                obj.put("address", __rs1.getString("address_1"));
                obj.put("telephone_number", __rs1.getString("telephone_number"));
                __jsonArr.put(obj);

            }
            __rs1.close();
            __stmt1.close();
            __conn.close();
            __objResponse.put("success", true);
            __objResponse.put("data", __jsonArr);

        } catch (Exception ex) {
            return Response.status(400).entity("{ERROR: " + ex.getMessage() + "}").build();
        }
        return Response.ok(String.valueOf(__objResponse), MediaType.APPLICATION_JSON).build();
    }

    @GET
    @Path("/images")
    @Produces("image/png")
    public Response _getImage(
            @QueryParam("item_code") String itemCode,
            @Context Request request
    ) {
        String strProvider = "DATA";
        String strDatabaseName = "wawa2_images";

        if (itemCode == null || itemCode.trim().isEmpty()) {
            return Response.status(400)
                    .type(MediaType.TEXT_PLAIN)
                    .entity("ERROR: item_code is required")
                    .build();
        }

        byte[] imageBytes = null;

        // กัน SQL injection
        String sql = "select image_file from images where image_id = ?";

        _routine routine = new _routine();

        try (Connection conn = routine._connect(strDatabaseName.toLowerCase(), _global.FILE_CONFIG(strProvider));
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, itemCode);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    imageBytes = rs.getBytes(1);
                }
            }

        } catch (Exception ex) {
            return Response.status(500)
                    .type(MediaType.TEXT_PLAIN)
                    .entity("ERROR: " + ex.getMessage())
                    .build();
        }

        if (imageBytes == null || imageBytes.length == 0) {
            return Response.status(Response.Status.NOT_FOUND)
                    .type(MediaType.TEXT_PLAIN)
                    .entity("ERROR: image not found")
                    .build();
        }

        // Cache-Control
        CacheControl cc = new CacheControl();
        cc.setPrivate(false);
        cc.setNoStore(false);
        cc.setNoCache(false);
        cc.setMaxAge(MAX_AGE_SECONDS);

        // ETag (ใช้ hash ของ bytes เพื่อให้ client revalidate แล้วได้ 304)
        EntityTag etag = new EntityTag(md5Hex(imageBytes));

        // ถ้า client ส่ง If-None-Match ที่ตรงกับ etag -> return 304
        Response.ResponseBuilder precond = request.evaluatePreconditions(etag);
        if (precond != null) {
            return precond
                    .cacheControl(cc)
                    .tag(etag)
                    .build();
        }

        // 200 OK + ส่งรูป
        return Response.ok(new ByteArrayInputStream(imageBytes))
                .type("image/png")
                .cacheControl(cc)
                .tag(etag)
                .header("Content-Length", String.valueOf(imageBytes.length))
                .build();
    }

    private String md5Hex(byte[] data) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] digest = md.digest(data);
            StringBuilder sb = new StringBuilder(digest.length * 2);
            for (byte b : digest) {
                sb.append(String.format("%02x", b & 0xff));
            }
            return sb.toString();
        } catch (Exception e) {
            // fallback กัน error
            return String.valueOf(data.length);
        }
    }

//    @Path("/images")
//    @GET
//    @Produces("image/png")
//    public Response _getImage(
//            @QueryParam("item_code") String strItemCode) {
//        String strProvider = "DATA";
//        String strDatabaseName = "wawa2_images";
//        String query = "select image_file from images  where image_id = '" + strItemCode + "'";
//
//        byte[] __value = new byte[1024];
//        _routine __routine = new _routine();
//        Connection __conn = __routine._connect(strDatabaseName.toLowerCase(), _global.FILE_CONFIG(strProvider));
//        try {
//            PreparedStatement __stmtHeader;
//            __stmtHeader = __conn.prepareStatement(query);
//            ResultSet __rsHead1 = __stmtHeader.executeQuery();
//            ResultSetMetaData __rsmd = __rsHead1.getMetaData();
//            int __colCount = __rsmd.getColumnCount();
//            while (__rsHead1.next()) {
//                for (int __i = 1; __i <= __colCount; __i++) {
//                    // String columnName = rsmd.getColumnName(i);
//                    __value = __rsHead1.getBytes(__i);
//                }
//            }
//            __conn.close();
//        } catch (Exception __ex) {
//
//        }
//
//        OutputStream out = null;
//
//        return Response.status(200).entity(new ByteArrayInputStream(__value)).build();
//    }
//    public JSONObject getProductPriceLocal(
//            String strICCode,
//            String strUnitCode,
//            String strQTY,
//            String strCustomerCode) {
//
//        String strProvider = "DATA";
//        String strDatabaseName = "wawa2";
//        String strVatType = "ภาษีรวมใน";
//        String strSaleType = "0";
//        String strVatRate = "7";
//        JSONObject __objResponse = new JSONObject();
//        __objResponse.put("success", false);
//        String strBarcode = "";
//
//        SimpleDateFormat ft = new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH);
//
//        String strCondition_Today = " ('" + ft.format(new Date()) + "' >= from_date  AND '" + ft.format(new Date()) + "' <= to_date) ";
//        String strCondition_QTY = " ('" + (strQTY.equals("0") ? "1" : strQTY) + "' >= from_qty AND '" + (strQTY.equals("0") ? "1" : strQTY) + "' <= to_qty) ";
//
//        String strCondition_Today_barcodeDiscount = " AND ('" + ft.format(new Date()) + "' >= date_begin  AND '" + ft.format(new Date()) + "' <= date_end) ";
//        String strCondition_QTY_barcodeDiscount = " AND ('" + (strQTY.equals("0") ? "1" : strQTY) + "' >= qty_begin AND '" + (strQTY.equals("0") ? "1" : strQTY) + "' <= qty_end) ";
//
//        String strField_Price = strVatType.equals("ภาษีแยกนอก") || strVatType.equals("Tax Excluded") ? "sale_price1" : "sale_price2";
//        String strSaleFilterType = Integer.parseInt(strSaleType) == 0 || Integer.parseInt(strSaleType) == 2 ? "2" : "1";
//        String strCondition_SaleType = " AND sale_type IN (0," + strSaleFilterType + ") ";
//        String strCondition_TransportType = "";
//
//        // 0 = ราคาตามลูกค้า , 1 = ราคาตามกลุ่มลูกค้า
//        // 2 = ราคาขายทั่วไป , 3 = ราคามาตราฐาน
//        // 4 = ราคาตามสูตร , 5 = ราคาตามสูตร
//        // 6 = ราคาตามบาร์โค้ด
//        myglobal __myGlobal = new myglobal();
//        List<String> __QueryList = new ArrayList<>();
//        String strSubWhere = " AND ("
//                + " (cust_group_2   = (SELECT group_sub_1 FROM ar_customer_detail  WHERE  ar_customer_detail.ar_code = '" + strCustomerCode + "')) "
//                + " OR (cust_group_2   = (SELECT group_sub_2 FROM ar_customer_detail  WHERE  ar_customer_detail.ar_code = '" + strCustomerCode + "')) "
//                + " OR (cust_group_2   = (SELECT group_sub_3 FROM ar_customer_detail  WHERE  ar_customer_detail.ar_code = '" + strCustomerCode + "')) "
//                + " OR (cust_group_2   = (SELECT group_sub_4 FROM ar_customer_detail  WHERE  ar_customer_detail.ar_code = '" + strCustomerCode + "')) "
//                + " OR (COALESCE(cust_group_2, '')= '')"
//                + ") ";
//
//        // 0 = ราคาตามลูกค้า
//        __QueryList.add("SELECT roworder ,ic_inventory_price.sale_price1, ic_inventory_price.sale_price2,ic_inventory_price.price_mode,ic_inventory_price.price_type "
//                + " FROM ic_inventory_price "
//                + " WHERE ic_inventory_price.ic_code='" + strICCode + "' "
//                + " AND ic_inventory_price.unit_code='" + strUnitCode + "' "
//                + " AND ic_inventory_price.cust_code='" + strCustomerCode + "' "
//                + " AND ic_inventory_price.price_type=3 "
//                + " AND " + strCondition_Today + " "
//                + " AND " + strCondition_QTY + " " + strCondition_SaleType + " " + strCondition_TransportType + " "
//                + " ORDER BY ic_inventory_price.price_mode DESC, ic_inventory_price.sale_type DESC, ic_inventory_price.transport_type DESC");
//
//        // 1 = ราคาตามกลุ่มลูกค้า
//        __QueryList.add("SELECT roworder ,ic_inventory_price.sale_price1, ic_inventory_price.sale_price2,ic_inventory_price.price_mode,ic_inventory_price.price_type "
//                + " FROM ic_inventory_price "
//                + " WHERE ic_inventory_price.ic_code='" + strICCode + "' "
//                + " AND ic_inventory_price.unit_code='" + strUnitCode + "' "
//                + " AND ic_inventory_price.cust_group_1=(SELECT ar_customer_detail.group_main FROM ar_customer_detail WHERE ar_customer_detail.ar_code='" + strCustomerCode + "') "
//                + " " + strSubWhere + " "
//                + " AND ic_inventory_price.price_type=2 "
//                + " AND " + strCondition_Today + " "
//                + " AND " + strCondition_QTY + " " + strCondition_SaleType + " " + strCondition_TransportType + " "
//                + " ORDER BY ic_inventory_price.price_mode DESC, ic_inventory_price.sale_type DESC, ic_inventory_price.transport_type DESC, ic_inventory_price.cust_group_2");
//
//        // 2 = ราคาขายทั่วไป
//        __QueryList.add("SELECT roworder ,ic_inventory_price.sale_price1, ic_inventory_price.sale_price2,ic_inventory_price.price_mode,ic_inventory_price.price_type "
//                + " FROM ic_inventory_price "
//                + " WHERE ic_inventory_price.ic_code='" + strICCode + "' "
//                + " AND ic_inventory_price.unit_code='" + strUnitCode + "' "
//                + " AND ic_inventory_price.price_type=1 "
//                + " AND " + strCondition_Today + " "
//                + " AND " + strCondition_QTY + " " + strCondition_SaleType + " " + strCondition_TransportType + " "
//                + " AND ic_inventory_price.price_mode=1 " // price_mode = 1
//                + " ORDER BY ic_inventory_price.price_mode DESC, ic_inventory_price.sale_type DESC, ic_inventory_price.transport_type DESC");
//
//        // 3 = ราคามาตราฐาน
//        __QueryList.add("SELECT roworder ,ic_inventory_price.sale_price1, ic_inventory_price.sale_price2,ic_inventory_price.price_mode,ic_inventory_price.price_type "
//                + " FROM ic_inventory_price "
//                + " WHERE ic_inventory_price.ic_code='" + strICCode + "' "
//                + " AND ic_inventory_price.unit_code='" + strUnitCode + "' "
//                + " AND ic_inventory_price.price_type=1 "
//                + " AND " + strCondition_Today + " "
//                + " AND " + strCondition_QTY + " " + strCondition_SaleType + " " + strCondition_TransportType + " "
//                + " AND ic_inventory_price.price_mode=0 " //price_mode = 0
//                + " ORDER BY ic_inventory_price.price_mode DESC, ic_inventory_price.sale_type DESC, ic_inventory_price.transport_type DESC");
//
//        // 4 = ราคาตามสูตร (ค้นหาระดับราคาลูกค้า)
//        __QueryList.add("SELECT ar_customer.price_level "
//                + "FROM ar_customer WHERE ar_customer.code = '" + strCustomerCode + "' ");
//
//        // 5 = ราคาตามสูตร
//        String strResultSaleType = "0";
//        switch (Integer.parseInt(strSaleType)) {
//            case 0: // ขายเชื่อ
//                strResultSaleType += ",2";
//                break;
//            case 1: // ขายสด
//                strResultSaleType += ",1";
//                break;
//        }
//
//        String strResultVatType = "0";
//        switch (strVatType) {
//            case "Tax Excluded":
//            case "ภาษีแยกนอก":
//                strResultVatType += ",1";
//                break;
//            case "Tax Included":
//            case "ภาษีรวมใน":
//                strResultVatType += ",2";
//            case "Zero Tax":
//            case "ยกเว้นภาษี":
//                strResultVatType += ",3";
//                break;
//        }
//
//        __QueryList.add("SELECT * FROM ic_inventory_price_formula "
//                + " WHERE ic_inventory_price_formula.ic_code='" + strICCode + "' "
//                + " AND ic_inventory_price_formula.unit_code='" + strUnitCode + "' "
//                + " AND ic_inventory_price_formula.sale_type IN (" + strResultSaleType + ") "
//                + " AND COALESCE(ic_inventory_price_formula.tax_type, 0) IN (" + strResultVatType + ") "
//                + " ORDER BY ic_inventory_price_formula.sale_type DESC");
//
//        // 6 = ราคาตามบาร์โค้ด
////        __QueryList.add("SELECT ic_inventory_barcode.price "
////                + " FROM ic_inventory_barcode WHERE ic_inventory_barcode.barcode='" + strBarCode + "'");
//        Integer get_last_price_type = 0;
//        Integer ic_price_formula_control = 0;
//        Integer lastPrice = -1;
//
//        try {
//            _routine __routine = new _routine(strDatabaseName, _global.FILE_CONFIG(strProvider));
//
//            try {
////                String __strQuery = "SELECT barcode FROM ic_inventory_barcode WHERE barcode='" + strICCode + "' AND unit_code='" + strUnitCode + "'";
//                String __strQuery = "SELECT barcode,price FROM ic_inventory_barcode WHERE ic_inventory_barcode.barcode='" + strICCode + "'";
//                ResultSet __rsDataBarcode;
//                __rsDataBarcode = __routine._excute(__strQuery, null);
//                while (__rsDataBarcode.next()) {
//                    strBarcode += (strBarcode.length() > 0) ? "," + __rsDataBarcode.getString("barcode") : __rsDataBarcode.getString("barcode");
//                }
//            } catch (Exception ex) {
//                //ex.printStackTrace();
//                __objResponse.put("err_msg", ex.getMessage());
//            }
//
//            try {
//                String __strQUERY0 = "SELECT get_last_price_type, ic_price_formula_control FROM erp_option";
//                ResultSet __rsData0;
//                __rsData0 = __routine._excute(__strQUERY0, null);
//                while (__rsData0.next()) {
//                    get_last_price_type = __rsData0.getInt("get_last_price_type");
//                    ic_price_formula_control = __rsData0.getInt("ic_price_formula_control");
//                }
//                __rsData0.close();
//            } catch (SQLException ex) {
//                //ex.printStackTrace();
//                __objResponse.put("err_msg", ex.getMessage());
//            }
//
//            switch (get_last_price_type) {
//                case 1: // ราคาขายล่าสุด
//                    lastPrice = 7;
//                    __QueryList.add("SELECT ic_trans_detail.price_exclude_vat, ic_trans_detail.price, "
//                            + " (SELECT vat_type FROM ic_trans WHERE ic_trans.doc_no=ic_trans_detail.doc_no AND ic_trans.trans_flag=ic_trans_detail.trans_flag) AS vat_type "
//                            + " FROM ic_trans_detail "
//                            + " WHERE ic_trans_detail.cust_code='" + strCustomerCode + "' "
//                            + " AND ic_trans_detail.item_code='" + strICCode + "' "
//                            + " AND ic_trans_detail.unit_code='" + strUnitCode + "' "
//                            + " AND ic_trans_detail.last_status=0 "
//                            + " AND ic_trans_detail.trans_flag=44 "
//                            + " AND ic_trans_detail.price_exclude_vat > 0 "
//                            + " ORDER BY ic_trans_detail.doc_date DESC, ic_trans_detail.doc_time DESC LIMIT 1");
//                    break;
//                case 2: // ราคาขายเฉลี่ย
//                    lastPrice = 7;
//                    __QueryList.add("SELECT SUM(ic_trans_detail.price_exclude_vat)/COUNT(*) AS ic_trans_detail.price_exclude_vat "
//                            + " FROM ic_trans_detail "
//                            + " WHERE ic_trans_detail.cust_code='" + strCustomerCode + "'"
//                            + " AND ic_trans_detail.item_code='" + strICCode + "' "
//                            + " AND ic_trans_detail.unit_code='" + strUnitCode + "' "
//                            + " AND ic_trans_detail.last_status=0 "
//                            + " AND ic_trans_detail.trans_flag=44 "
//                            + " AND ic_trans_detail.price_exclude_vat > 0 "
//                            + " GROUP BY ic_trans_detail.item_code='" + strICCode + "' AND ic_trans_detail.unit_code='" + strUnitCode + "'");
//                    break;
//                default:
//                    break;
//            }
//
//            // ลดตามกลุ่ม7
//            __QueryList.add("select discount_word as discount from ic_inventory_barcode_price where "
//                    + "barcode = (select barcode from ic_inventory_barcode where ic_code = '" + strICCode + "' and unit_code = '" + strUnitCode + "' limit 1) \n"
//                    + "and customer_group = (SELECT ar_customer_detail.group_main FROM ar_customer_detail WHERE ar_customer_detail.ar_code='" + strCustomerCode + "') \n"
//                    + strCondition_Today_barcodeDiscount + strCondition_QTY_barcodeDiscount
//                    + "order by roworder desc limit 1");
//
//            // ลดตามลูกค้า8
//            __QueryList.add("SELECT roworder, ic_inventory_discount.discount "
//                    + " FROM ic_inventory_discount "
//                    + " WHERE ic_inventory_discount.ic_code='" + strICCode + "' "
//                    + " AND ic_inventory_discount.unit_code='" + strUnitCode + "' "
//                    + " AND ic_inventory_discount.cust_code='" + strCustomerCode + "' "
//                    + " AND ic_inventory_discount.discount_type=2 "
//                    + " AND " + strCondition_Today + " "
//                    + " AND " + strCondition_QTY + " " + strCondition_SaleType + " " + strCondition_TransportType + " "
//                    + " ORDER BY line_number");
//
//            // ลดตามกลุ่ม9
//            __QueryList.add("SELECT roworder, ic_inventory_discount.discount "
//                    + " FROM ic_inventory_discount "
//                    + " WHERE ic_inventory_discount.ic_code='" + strICCode + "' "
//                    + " AND ic_inventory_discount.unit_code='" + strUnitCode + "' "
//                    + " AND ic_inventory_discount.cust_group_1=(SELECT ar_customer_detail.group_main FROM ar_customer_detail WHERE ar_customer_detail.ar_code='" + strCustomerCode + "') "
//                    + " " + strSubWhere + " "
//                    + " AND ic_inventory_discount.discount_type=1 "
//                    + " AND " + strCondition_Today + " "
//                    + " AND " + strCondition_QTY + " " + strCondition_SaleType + " " + strCondition_TransportType + " "
//                    + "ORDER BY roworder");
//
//            // ลดทั่วไป10
//            __QueryList.add("SELECT roworder, ic_inventory_discount.discount "
//                    + " FROM ic_inventory_discount "
//                    + " WHERE ic_inventory_discount.ic_code='" + strICCode + "' "
//                    + " AND ic_inventory_discount.unit_code='" + strUnitCode + "' "
//                    + " AND ic_inventory_discount.discount_type=0 "
//                    + " AND " + strCondition_Today + " "
//                    + " AND " + strCondition_QTY + " " + strCondition_SaleType + " " + strCondition_TransportType + " ");
//
//            JSONArray __JSONArr = new JSONArray();
//            JSONObject tmpList = new JSONObject();
//            Boolean __foundPrice = false;
//            Boolean __foundByCondition = false;
//
//            try {
//                ResultSet __rsData1;
//                __rsData1 = __routine._excute(__QueryList.get(0), null);
//                System.out.println(__QueryList.get(0));
//                while (__rsData1.next()) {
//                    __foundPrice = true;
//                    __foundByCondition = true;
//                    tmpList.put("price1", __rsData1.getString("sale_price1"));
//                    tmpList.put("price2", __rsData1.getString("sale_price2"));
//                    tmpList.put("price", __rsData1.getString("sale_price2"));
//                    tmpList.put("mode", __rsData1.getString("price_mode"));
//                    tmpList.put("roworder", __rsData1.getString("price_type"));
//                    tmpList.put("query", __QueryList.get(0));
//                    tmpList.put("type", "1");
//                }
//                __rsData1.close();
//            } catch (SQLException ex) {
//                //ex.printStackTrace();
//                __objResponse.put("err_msg", ex.getMessage());
//            }
//
//            if (!__foundByCondition) {
//                try {
//                    ResultSet __rsData2;
//                    __rsData2 = __routine._excute(__QueryList.get(1), null);
//                    // System.out.println(__QueryList.get(1));
//                    while (__rsData2.next()) {
//                        __foundPrice = true;
//                        __foundByCondition = true;
//                        tmpList.put("price1", __rsData2.getString("sale_price1"));
//                        tmpList.put("price2", __rsData2.getString("sale_price2"));
//                        tmpList.put("price", __rsData2.getString("sale_price2"));
//                        tmpList.put("mode", __rsData2.getString("price_mode"));
//                        tmpList.put("roworder", __rsData2.getString("price_type"));
//                        tmpList.put("query", __QueryList.get(1));
//                        tmpList.put("type", "2");
//                    }
//                    __rsData2.close();
//                } catch (SQLException ex) {
//                    //ex.printStackTrace();
//                    __objResponse.put("err_msg", ex.getMessage());
//                }
//            }
//
//            if (!__foundByCondition) {
//                try {
//                    ResultSet __rsData2;
//                    __rsData2 = __routine._excute(__QueryList.get(2), null);
//                    //System.out.println(__QueryList.get(2));
//                    while (__rsData2.next()) {
//                        __foundPrice = true;
//                        __foundByCondition = true;
//                        tmpList.put("price1", __rsData2.getString("sale_price1"));
//                        tmpList.put("price2", __rsData2.getString("sale_price2"));
//                        tmpList.put("price", __rsData2.getString("sale_price2"));
//                        tmpList.put("mode", __rsData2.getString("price_mode"));
//                        tmpList.put("roworder", __rsData2.getString("price_type"));
//                        tmpList.put("query", __QueryList.get(2));
//                        tmpList.put("type", "3");
//                    }
//                    __rsData2.close();
//                } catch (SQLException ex) {
//                    //ex.printStackTrace();
//                    __objResponse.put("err_msg", ex.getMessage());
//                }
//            }
//
//            if (!__foundByCondition) {
//                try {
//                    ResultSet __rsData2;
//                    __rsData2 = __routine._excute(__QueryList.get(3), null);
//                    // System.out.println(__QueryList.get(3));
//                    while (__rsData2.next()) {
//                        __foundPrice = true;
//                        __foundByCondition = true;
//                        tmpList.put("price1", __rsData2.getString("sale_price1"));
//                        tmpList.put("price2", __rsData2.getString("sale_price2"));
//                        tmpList.put("price", __rsData2.getString("sale_price2"));
//                        tmpList.put("mode", __rsData2.getString("price_mode"));
//                        tmpList.put("roworder", __rsData2.getString("price_type"));
//                        tmpList.put("query", __QueryList.get(3));
//                        tmpList.put("type", "3");
//                    }
//                    __rsData2.close();
//                } catch (SQLException ex) {
//                    //ex.printStackTrace();
//                    __objResponse.put("err_msg", ex.getMessage());
//                }
//            }
//
//            if (!__foundPrice) {
//                try {
//                    Integer __priceLevel = 0;
//                    ResultSet __rsData2;
//                    __rsData2 = __routine._excute(__QueryList.get(4), null);
//                    //  System.out.println(__QueryList.get(4));
//                    while (__rsData2.next()) {
//                        __priceLevel = __rsData2.getInt("price_level");
//                    }
//                    __rsData2.close();
//                    __rsData2 = __routine._excute(__QueryList.get(5), null);
//                    System.out.println(__QueryList.get(4));
//                    while (__rsData2.next()) {
//                        __foundPrice = true;
//                        String strPriceStandard = __rsData2.getString("price_0");
//                        String strFormula = strPriceStandard;
//                        switch (__priceLevel) {
//                            case 1:
//                                strFormula = __rsData2.getString("price_1");
//                                break;
//                            case 2:
//                                strFormula = __rsData2.getString("price_2");
//                                break;
//                            case 3:
//                                strFormula = __rsData2.getString("price_3");
//                                break;
//                            case 4:
//                                strFormula = __rsData2.getString("price_4");
//                                break;
//                            case 5:
//                                strFormula = __rsData2.getString("price_5");
//                                break;
//                            case 6:
//                                strFormula = __rsData2.getString("price_6");
//                                break;
//                            case 7:
//                                strFormula = __rsData2.getString("price_7");
//                                break;
//                            case 8:
//                                strFormula = __rsData2.getString("price_8");
//                                break;
//                            case 9:
//                                strFormula = __rsData2.getString("price_9");
//                                break;
//                        }
//
//                        String strResultPrice = __myGlobal._calcFormulaPrice(strQTY, strPriceStandard, (strFormula == null ? "" : strFormula));
//                        tmpList.put("price", strResultPrice);
//                        tmpList.put("price2", strResultPrice);
//                        tmpList.put("mode", "6");
//                        tmpList.put("roworder", "0");
//                        tmpList.put("query", "strFormula " + strFormula);
//                        tmpList.put("type", "6");
//                    }
//                    __rsData2.close();
//                } catch (SQLException ex) {
//                    //ex.printStackTrace();
//                    __objResponse.put("err_msg", ex.getMessage());
//                }
//            }
//
//            if (!__foundPrice && strBarcode.trim().length() > 0) {
//                try {
//                    // ค้นหาตามบาร์โค้ด
//                    String[] sptBarcode = strBarcode.split(",");
//                    JSONArray arrBarcode = new JSONArray();
//                    for (String barcode : sptBarcode) {
//                        ResultSet __rsData2;
//                        //  System.out.println("SELECT price FROM ic_inventory_barcode WHERE barcode='" + barcode + "'");
//                        __rsData2 = __routine._excute("SELECT price FROM ic_inventory_barcode WHERE barcode='" + barcode + "'", null);
//                        while (__rsData2.next()) {
//                            __foundPrice = true;
//                            JSONObject objBarcode = new JSONObject();
//                            objBarcode.put("price", __rsData2.getString("price"));
//                            objBarcode.put("price2", __rsData2.getString("price"));
//                            objBarcode.put("mode", "5");
//                            objBarcode.put("barcode", barcode);
//                            objBarcode.put("roworder", "0");
//                            objBarcode.put("type", "5");
//
//                            arrBarcode.put(objBarcode);
//                        }
//                        __rsData2.close();
//                    }
//                    tmpList.put("data", arrBarcode);
//                } catch (SQLException ex) {
//                    //ex.printStackTrace();
//                    __objResponse.put("err_msg", ex.getMessage());
//                }
//            }
//
//            if (!__foundPrice && lastPrice != -1) {
//                try {
//                    // ราคาขายล่าสุด หาร ราคาขายเฉลี่ย
//                    ResultSet __rsData2;
//                    __rsData2 = __routine._excute(__QueryList.get(lastPrice), null);
//                    //   System.out.println(__QueryList.get(lastPrice));
//                    __rsData2.next();
//                    while (__rsData2.next()) {
//                        __foundPrice = true;
//                        Integer _price = __rsData2.getInt("price_exclude_vat");
//
//                        if (strVatType.equals("ภาษีรวมใน") || strVatType.equals("Tax Included")) {
//                            _price = _price + (_price * (Integer.parseInt(strVatRate) / 100));
//                        }
//
//                        tmpList.put("price2", _price);
//                        tmpList.put("mode", "5");
//                        tmpList.put("roworder", "0");
//                        tmpList.put("query", __QueryList.get(lastPrice));
//                        tmpList.put("type", "7");
//                    }
//                    __rsData2.close();
//                } catch (SQLException ex) {
//                    //ex.printStackTrace();
//                    __objResponse.put("err_msg", ex.getMessage());
//                }
//            }
//
//            String strPriceStandard = "";
//
//            if (__foundPrice && ic_price_formula_control == 1) {
//                try {
//                    ResultSet __rsData2;
//                    __rsData2 = __routine._excute(__QueryList.get(5), null);
//                    //       System.out.println(__QueryList.get(5));
//                    while (__rsData2.next()) {
//                        strPriceStandard = __rsData2.getString("price_0");
//                        tmpList.put("stand_price", strPriceStandard);
//                    }
//                    __rsData2.close();
//                } catch (SQLException ex) {
//                    //ex.printStackTrace();
//                    __objResponse.put("err_msg", ex.getMessage());
//                }
//            }
//
//            // หาส่วนลด
//            Boolean __foundDiscount = false;
//            String __strDefaultDiscount = "";
//            try {
//                ResultSet __rsData3;
//                __rsData3 = __routine._excute(__QueryList.get(7), null);
//                //   System.out.println(__QueryList.get(7));
//                while (__rsData3.next()) {
//                    __foundDiscount = true;
//                    __strDefaultDiscount = __rsData3.getString("discount");
//                    tmpList.put("defaultDiscount", __strDefaultDiscount);
//                }
//                __rsData3.close();
//            } catch (SQLException ex) {
//                __objResponse.put("err_msg", ex.getMessage());
//            }
//
//            if (!__foundDiscount) {
//                try {
//                    ResultSet __rsData3;
//                    __rsData3 = __routine._excute(__QueryList.get(8), null);
//                    //    System.out.println(__QueryList.get(8));
//                    while (__rsData3.next()) {
//                        __foundDiscount = true;
//                        __strDefaultDiscount = __rsData3.getString("discount");
//                        tmpList.put("defaultDiscount", __strDefaultDiscount);
//                    }
//                    __rsData3.close();
//                } catch (SQLException ex) {
//                    __objResponse.put("err_msg", ex.getMessage());
//                }
//            }
//
//            // หาส่วนลดต่อไป..
//            if (!__foundDiscount) {
//                try {
//                    ResultSet __rsData3;
//                    __rsData3 = __routine._excute(__QueryList.get(9), null);
//                    //    System.out.println(__QueryList.get(9));
//                    while (__rsData3.next()) {
//                        __foundDiscount = true;
//                        __strDefaultDiscount = __rsData3.getString("discount");
//                        tmpList.put("defaultDiscount", __strDefaultDiscount);
//                    }
//                    __rsData3.close();
//                } catch (SQLException ex) {
//                    //ex.printStackTrace();
//                    __objResponse.put("err_msg", ex.getMessage());
//                }
//            }
//
//            //  System.out.println("tmpList " + tmpList);
//            __JSONArr.put(tmpList);
//
//            __objResponse.put("success", true);
//            __objResponse.put("data", __JSONArr);
//        } catch (Exception ex) {
//            //ex.printStackTrace();
//            __objResponse.put("err_msg", ex.getMessage());
//        }
//        return __objResponse;
//    }
    public JSONObject getProductPriceLocal(
            String icCode,
            String unitCode,
            String qty,
            String customerCode) {

        JSONObject res = new JSONObject();
        res.put("success", false);

        try {
            _routine routine = new _routine("wawa2", _global.FILE_CONFIG("DATA"));
            PriceContext ctx = loadPriceContext(routine, customerCode);

            String condToday = "('" + new SimpleDateFormat("yyyy-MM-dd").format(new Date()) + "' BETWEEN from_date AND to_date)";
            String condQty = "('" + qty + "' BETWEEN from_qty AND to_qty)";
            String condSaleType = "";

            JSONObject price = findBasePrice(
                    routine, icCode, unitCode, qty,
                    customerCode, condToday, condQty, condSaleType
            );

            if (!price.has("price")) {
                price = findFormulaPrice(routine, ctx, icCode, unitCode, qty);
            }

            if (!price.has("price") && ctx.getLastPriceType > 0) {
                price = findLastPrice(routine, ctx, icCode, unitCode, customerCode);
            }

            JSONArray arr = new JSONArray();
            arr.put(price);

            res.put("success", true);
            res.put("data", arr);

        } catch (Exception ex) {
            res.put("err_msg", ex.getMessage());
        }

        return res;
    }

    private String findDiscount(
            _routine routine,
            List<String> queries) throws SQLException, Exception {

        for (String q : queries) {
            ResultSet rs = routine._excute(q, null);
            if (rs.next()) {
                String d = rs.getString("discount");
                rs.close();
                return d;
            }
            rs.close();
        }
        return "";
    }

    private JSONObject findLastPrice(
            _routine routine,
            PriceContext ctx,
            String icCode,
            String unitCode,
            String customerCode) throws SQLException, Exception {

        String sql
                = "SELECT price_exclude_vat FROM ic_trans_detail "
                + "WHERE cust_code='" + customerCode + "' "
                + "AND item_code='" + icCode + "' "
                + "AND unit_code='" + unitCode + "' "
                + "AND last_status=0 "
                + "AND trans_flag=44 "
                + "ORDER BY doc_date DESC, doc_time DESC LIMIT 1";

        ResultSet rs = routine._excute(sql, null);
        JSONObject price = new JSONObject();

        if (rs.next()) {
            int p = rs.getInt("price_exclude_vat");
            price.put("price", p);
            price.put("price2", p);
            price.put("mode", "LAST_PRICE");
        }
        rs.close();
        return price;
    }

    private JSONObject findFormulaPrice(
            _routine routine,
            PriceContext ctx,
            String icCode,
            String unitCode,
            String qty) throws SQLException, Exception {

        ResultSet rs = routine._excute(
                "SELECT * FROM ic_inventory_price_formula "
                + "WHERE ic_code='" + icCode + "' "
                + "AND unit_code='" + unitCode + "'",
                null
        );

        JSONObject price = new JSONObject();
        myglobal g = new myglobal();

        if (rs.next()) {
            String standard = rs.getString("price_0");
            String formula;

            switch (ctx.priceLevel) {
                case 1:
                    formula = rs.getString("price_1");
                    break;
                case 2:
                    formula = rs.getString("price_2");
                    break;
                case 3:
                    formula = rs.getString("price_3");
                    break;
                default:
                    formula = standard;
            }

            String result = g._calcFormulaPrice(qty, standard, formula);
            price.put("price", result);
            price.put("price2", result);
            price.put("mode", "FORMULA");
        }
        rs.close();
        return price;
    }

    private JSONObject findBasePrice(
            _routine routine,
            String icCode,
            String unitCode,
            String qty,
            String customerCode,
            String condToday,
            String condQty,
            String condSaleType) throws SQLException, Exception {

        String sql
                = "SELECT sale_price1, sale_price2, price_mode, price_type "
                + "FROM ic_inventory_price "
                + "WHERE ic_code='" + icCode + "' "
                + "AND unit_code='" + unitCode + "' "
                + "AND ("
                + " cust_code='" + customerCode + "' "
                + " OR cust_group_1=(SELECT group_main FROM ar_customer_detail WHERE ar_code='" + customerCode + "') "
                + " OR price_type=1 "
                + ") "
                + "AND " + condToday
                + "AND " + condQty
                + condSaleType
                + "ORDER BY "
                + "CASE "
                + " WHEN cust_code='" + customerCode + "' THEN 1 "
                + " WHEN cust_group_1 IS NOT NULL THEN 2 "
                + " WHEN price_type=1 AND price_mode=1 THEN 3 "
                + " WHEN price_type=1 AND price_mode=0 THEN 4 "
                + " ELSE 99 END, "
                + "price_mode DESC";

        ResultSet rs = routine._excute(sql, null);
        JSONObject price = new JSONObject();

        if (rs.next()) {
            price.put("price", rs.getString("sale_price2"));
            price.put("price2", rs.getString("sale_price2"));
            price.put("mode", rs.getString("price_mode"));
            price.put("type", "BASE");
        }
        rs.close();
        return price;
    }

    private PriceContext loadPriceContext(
            _routine routine,
            String customerCode) throws SQLException, Exception {

        PriceContext ctx = new PriceContext();
        ctx.vatType = "ภาษีรวมใน";
        ctx.vatRate = "7";

        ResultSet rs = routine._excute(
                "SELECT get_last_price_type, ic_price_formula_control FROM erp_option",
                null
        );
        if (rs.next()) {
            ctx.getLastPriceType = rs.getInt("get_last_price_type");
            ctx.icPriceFormulaControl = rs.getInt("ic_price_formula_control");
        }
        rs.close();

        rs = routine._excute(
                "SELECT price_level FROM ar_customer WHERE code='" + customerCode + "'",
                null
        );
        if (rs.next()) {
            ctx.priceLevel = rs.getInt("price_level");
        }
        rs.close();

        return ctx;
    }

    class PriceContext {

        int getLastPriceType;
        int icPriceFormulaControl;
        int priceLevel;
        String vatType;
        String vatRate;
    }

    @GET
    @Path("/getPriceSales") // ดึงราคา
    public Response getPriceSales(
            @QueryParam("ic_code") String strICCode,
            @QueryParam("unit_code") String strUnitCode,
            @QueryParam("qty") String strQTY,
            @QueryParam("cust_code") String strCustomerCode,
            @QueryParam("vat_rate") String strVatRate) {

        String strProvider = "DATA";
        String strDatabaseName = "wawa2";
        String strVatType = "ภาษีรวมใน";
        String strSaleType = "0";
        JSONObject __objResponse = new JSONObject();
        __objResponse.put("success", false);
        String strBarcode = "";

        SimpleDateFormat ft = new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH);

        String strCondition_Today = " ('" + ft.format(new Date()) + "' >= from_date  AND '" + ft.format(new Date()) + "' <= to_date) ";
        String strCondition_QTY = " ('" + (strQTY.equals("0") ? "1" : strQTY) + "' >= from_qty AND '" + (strQTY.equals("0") ? "1" : strQTY) + "' <= to_qty) ";

        String strCondition_Today_barcodeDiscount = " AND ('" + ft.format(new Date()) + "' >= date_begin  AND '" + ft.format(new Date()) + "' <= date_end) ";
        String strCondition_QTY_barcodeDiscount = " AND ('" + (strQTY.equals("0") ? "1" : strQTY) + "' >= qty_begin AND '" + (strQTY.equals("0") ? "1" : strQTY) + "' <= qty_end) ";

        String strField_Price = strVatType.equals("ภาษีแยกนอก") || strVatType.equals("Tax Excluded") ? "sale_price1" : "sale_price2";
        String strSaleFilterType = Integer.parseInt(strSaleType) == 0 || Integer.parseInt(strSaleType) == 2 ? "2" : "1";
        String strCondition_SaleType = " AND sale_type IN (0," + strSaleFilterType + ") ";
        String strCondition_TransportType = "";

        // 0 = ราคาตามลูกค้า , 1 = ราคาตามกลุ่มลูกค้า
        // 2 = ราคาขายทั่วไป , 3 = ราคามาตราฐาน
        // 4 = ราคาตามสูตร , 5 = ราคาตามสูตร
        // 6 = ราคาตามบาร์โค้ด
        myglobal __myGlobal = new myglobal();
        List<String> __QueryList = new ArrayList<>();
        String strSubWhere = " AND ("
                + " (cust_group_2   = (SELECT group_sub_1 FROM ar_customer_detail  WHERE  ar_customer_detail.ar_code = '" + strCustomerCode + "')) "
                + " OR (cust_group_2   = (SELECT group_sub_2 FROM ar_customer_detail  WHERE  ar_customer_detail.ar_code = '" + strCustomerCode + "')) "
                + " OR (cust_group_2   = (SELECT group_sub_3 FROM ar_customer_detail  WHERE  ar_customer_detail.ar_code = '" + strCustomerCode + "')) "
                + " OR (cust_group_2   = (SELECT group_sub_4 FROM ar_customer_detail  WHERE  ar_customer_detail.ar_code = '" + strCustomerCode + "')) "
                + " OR (COALESCE(cust_group_2, '')= '')"
                + ") ";

        // 0 = ราคาตามลูกค้า
        __QueryList.add("SELECT roworder ,ic_inventory_price.sale_price1, ic_inventory_price.sale_price2,ic_inventory_price.price_mode,ic_inventory_price.price_type "
                + " FROM ic_inventory_price "
                + " WHERE ic_inventory_price.ic_code='" + strICCode + "' "
                + " AND ic_inventory_price.unit_code='" + strUnitCode + "' "
                + " AND ic_inventory_price.cust_code='" + strCustomerCode + "' "
                + " AND ic_inventory_price.price_type=3 "
                + " AND " + strCondition_Today + " "
                + " AND " + strCondition_QTY + " " + strCondition_SaleType + " " + strCondition_TransportType + " "
                + " ORDER BY ic_inventory_price.price_mode DESC, ic_inventory_price.sale_type DESC, ic_inventory_price.transport_type DESC");

        // 1 = ราคาตามกลุ่มลูกค้า
        __QueryList.add("SELECT roworder ,ic_inventory_price.sale_price1, ic_inventory_price.sale_price2,ic_inventory_price.price_mode,ic_inventory_price.price_type "
                + " FROM ic_inventory_price "
                + " WHERE ic_inventory_price.ic_code='" + strICCode + "' "
                + " AND ic_inventory_price.unit_code='" + strUnitCode + "' "
                + " AND ic_inventory_price.cust_group_1=(SELECT ar_customer_detail.group_main FROM ar_customer_detail WHERE ar_customer_detail.ar_code='" + strCustomerCode + "') "
                + " " + strSubWhere + " "
                + " AND ic_inventory_price.price_type=2 "
                + " AND " + strCondition_Today + " "
                + " AND " + strCondition_QTY + " " + strCondition_SaleType + " " + strCondition_TransportType + " "
                + " ORDER BY ic_inventory_price.price_mode DESC, ic_inventory_price.sale_type DESC, ic_inventory_price.transport_type DESC, ic_inventory_price.cust_group_2");

        // 2 = ราคาขายทั่วไป
        __QueryList.add("SELECT roworder ,ic_inventory_price.sale_price1, ic_inventory_price.sale_price2,ic_inventory_price.price_mode,ic_inventory_price.price_type "
                + " FROM ic_inventory_price "
                + " WHERE ic_inventory_price.ic_code='" + strICCode + "' "
                + " AND ic_inventory_price.unit_code='" + strUnitCode + "' "
                + " AND ic_inventory_price.price_type=1 "
                + " AND " + strCondition_Today + " "
                + " AND " + strCondition_QTY + " " + strCondition_SaleType + " " + strCondition_TransportType + " "
                + " AND ic_inventory_price.price_mode=1 " // price_mode = 1
                + " ORDER BY ic_inventory_price.price_mode DESC, ic_inventory_price.sale_type DESC, ic_inventory_price.transport_type DESC");

        // 3 = ราคามาตราฐาน
        __QueryList.add("SELECT roworder ,ic_inventory_price.sale_price1, ic_inventory_price.sale_price2,ic_inventory_price.price_mode,ic_inventory_price.price_type "
                + " FROM ic_inventory_price "
                + " WHERE ic_inventory_price.ic_code='" + strICCode + "' "
                + " AND ic_inventory_price.unit_code='" + strUnitCode + "' "
                + " AND ic_inventory_price.price_type=1 "
                + " AND " + strCondition_Today + " "
                + " AND " + strCondition_QTY + " " + strCondition_SaleType + " " + strCondition_TransportType + " "
                + " AND ic_inventory_price.price_mode=0 " //price_mode = 0
                + " ORDER BY ic_inventory_price.price_mode DESC, ic_inventory_price.sale_type DESC, ic_inventory_price.transport_type DESC");

        // 4 = ราคาตามสูตร (ค้นหาระดับราคาลูกค้า)
        __QueryList.add("SELECT ar_customer.price_level "
                + "FROM ar_customer WHERE ar_customer.code = '" + strCustomerCode + "' ");

        // 5 = ราคาตามสูตร
        String strResultSaleType = "0";
        switch (Integer.parseInt(strSaleType)) {
            case 0: // ขายเชื่อ
                strResultSaleType += ",2";
                break;
            case 1: // ขายสด
                strResultSaleType += ",1";
                break;
        }

        String strResultVatType = "0";
        switch (strVatType) {
            case "Tax Excluded":
            case "ภาษีแยกนอก":
                strResultVatType += ",1";
                break;
            case "Tax Included":
            case "ภาษีรวมใน":
                strResultVatType += ",2";
            case "Zero Tax":
            case "ยกเว้นภาษี":
                strResultVatType += ",3";
                break;
        }

        __QueryList.add("SELECT * FROM ic_inventory_price_formula "
                + " WHERE ic_inventory_price_formula.ic_code='" + strICCode + "' "
                + " AND ic_inventory_price_formula.unit_code='" + strUnitCode + "' "
                + " AND ic_inventory_price_formula.sale_type IN (" + strResultSaleType + ") "
                + " AND COALESCE(ic_inventory_price_formula.tax_type, 0) IN (" + strResultVatType + ") "
                + " ORDER BY ic_inventory_price_formula.sale_type DESC");

        // 6 = ราคาตามบาร์โค้ด
//        __QueryList.add("SELECT ic_inventory_barcode.price "
//                + " FROM ic_inventory_barcode WHERE ic_inventory_barcode.barcode='" + strBarCode + "'");
        Integer get_last_price_type = 0;
        Integer ic_price_formula_control = 0;
        Integer lastPrice = -1;

        try {
            _routine __routine = new _routine(strDatabaseName, _global.FILE_CONFIG(strProvider));

            try {
//                String __strQuery = "SELECT barcode FROM ic_inventory_barcode WHERE barcode='" + strICCode + "' AND unit_code='" + strUnitCode + "'";
                String __strQuery = "SELECT barcode,price FROM ic_inventory_barcode WHERE ic_inventory_barcode.barcode='" + strICCode + "'";
                ResultSet __rsDataBarcode;
                __rsDataBarcode = __routine._excute(__strQuery, null);
                while (__rsDataBarcode.next()) {
                    strBarcode += (strBarcode.length() > 0) ? "," + __rsDataBarcode.getString("barcode") : __rsDataBarcode.getString("barcode");
                }
            } catch (Exception ex) {
                //ex.printStackTrace();
                __objResponse.put("err_msg", ex.getMessage());
            }

            try {
                String __strQUERY0 = "SELECT get_last_price_type, ic_price_formula_control FROM erp_option";
                ResultSet __rsData0;
                __rsData0 = __routine._excute(__strQUERY0, null);
                while (__rsData0.next()) {
                    get_last_price_type = __rsData0.getInt("get_last_price_type");
                    ic_price_formula_control = __rsData0.getInt("ic_price_formula_control");
                }
                __rsData0.close();
            } catch (SQLException ex) {
                //ex.printStackTrace();
                __objResponse.put("err_msg", ex.getMessage());
            }

            switch (get_last_price_type) {
                case 1: // ราคาขายล่าสุด
                    lastPrice = 7;
                    __QueryList.add("SELECT ic_trans_detail.price_exclude_vat, ic_trans_detail.price, "
                            + " (SELECT vat_type FROM ic_trans WHERE ic_trans.doc_no=ic_trans_detail.doc_no AND ic_trans.trans_flag=ic_trans_detail.trans_flag) AS vat_type "
                            + " FROM ic_trans_detail "
                            + " WHERE ic_trans_detail.cust_code='" + strCustomerCode + "' "
                            + " AND ic_trans_detail.item_code='" + strICCode + "' "
                            + " AND ic_trans_detail.unit_code='" + strUnitCode + "' "
                            + " AND ic_trans_detail.last_status=0 "
                            + " AND ic_trans_detail.trans_flag=44 "
                            + " AND ic_trans_detail.price_exclude_vat > 0 "
                            + " ORDER BY ic_trans_detail.doc_date DESC, ic_trans_detail.doc_time DESC LIMIT 1");
                    break;
                case 2: // ราคาขายเฉลี่ย
                    lastPrice = 7;
                    __QueryList.add("SELECT SUM(ic_trans_detail.price_exclude_vat)/COUNT(*) AS ic_trans_detail.price_exclude_vat "
                            + " FROM ic_trans_detail "
                            + " WHERE ic_trans_detail.cust_code='" + strCustomerCode + "'"
                            + " AND ic_trans_detail.item_code='" + strICCode + "' "
                            + " AND ic_trans_detail.unit_code='" + strUnitCode + "' "
                            + " AND ic_trans_detail.last_status=0 "
                            + " AND ic_trans_detail.trans_flag=44 "
                            + " AND ic_trans_detail.price_exclude_vat > 0 "
                            + " GROUP BY ic_trans_detail.item_code='" + strICCode + "' AND ic_trans_detail.unit_code='" + strUnitCode + "'");
                    break;
                default:
                    break;
            }

            // ลดตามกลุ่ม7
            __QueryList.add("select discount_word as discount from ic_inventory_barcode_price where "
                    + "barcode = (select barcode from ic_inventory_barcode where ic_code = '" + strICCode + "' and unit_code = '" + strUnitCode + "' limit 1) \n"
                    + "and customer_group = (SELECT ar_customer_detail.group_main FROM ar_customer_detail WHERE ar_customer_detail.ar_code='" + strCustomerCode + "') \n"
                    + strCondition_Today_barcodeDiscount + strCondition_QTY_barcodeDiscount
                    + "order by roworder desc limit 1");

            // ลดตามลูกค้า8
            __QueryList.add("SELECT roworder, ic_inventory_discount.discount "
                    + " FROM ic_inventory_discount "
                    + " WHERE ic_inventory_discount.ic_code='" + strICCode + "' "
                    + " AND ic_inventory_discount.unit_code='" + strUnitCode + "' "
                    + " AND ic_inventory_discount.cust_code='" + strCustomerCode + "' "
                    + " AND ic_inventory_discount.discount_type=2 "
                    + " AND " + strCondition_Today + " "
                    + " AND " + strCondition_QTY + " " + strCondition_SaleType + " " + strCondition_TransportType + " "
                    + " ORDER BY line_number");

            // ลดตามกลุ่ม9
            __QueryList.add("SELECT roworder, ic_inventory_discount.discount "
                    + " FROM ic_inventory_discount "
                    + " WHERE ic_inventory_discount.ic_code='" + strICCode + "' "
                    + " AND ic_inventory_discount.unit_code='" + strUnitCode + "' "
                    + " AND ic_inventory_discount.cust_group_1=(SELECT ar_customer_detail.group_main FROM ar_customer_detail WHERE ar_customer_detail.ar_code='" + strCustomerCode + "') "
                    + " " + strSubWhere + " "
                    + " AND ic_inventory_discount.discount_type=1 "
                    + " AND " + strCondition_Today + " "
                    + " AND " + strCondition_QTY + " " + strCondition_SaleType + " " + strCondition_TransportType + " "
                    + "ORDER BY roworder");

            // ลดทั่วไป10
            __QueryList.add("SELECT roworder, ic_inventory_discount.discount "
                    + " FROM ic_inventory_discount "
                    + " WHERE ic_inventory_discount.ic_code='" + strICCode + "' "
                    + " AND ic_inventory_discount.unit_code='" + strUnitCode + "' "
                    + " AND ic_inventory_discount.discount_type=0 "
                    + " AND " + strCondition_Today + " "
                    + " AND " + strCondition_QTY + " " + strCondition_SaleType + " " + strCondition_TransportType + " ");

            JSONArray __JSONArr = new JSONArray();
            JSONObject tmpList = new JSONObject();
            Boolean __foundPrice = false;
            Boolean __foundByCondition = false;

            try {
                ResultSet __rsData1;
                __rsData1 = __routine._excute(__QueryList.get(0), null);
                //System.out.println(__QueryList.get(0));
                while (__rsData1.next()) {
                    __foundPrice = true;
                    __foundByCondition = true;
                    tmpList.put("price1", __rsData1.getString("sale_price1"));
                    tmpList.put("price2", __rsData1.getString("sale_price2"));
                    tmpList.put("price", __rsData1.getString("sale_price2"));
                    tmpList.put("mode", __rsData1.getString("price_mode"));
                    tmpList.put("roworder", __rsData1.getString("price_mode"));
                    tmpList.put("query", __QueryList.get(0));
                    tmpList.put("type", "1");
                }
                __rsData1.close();
            } catch (SQLException ex) {
                //ex.printStackTrace();
                __objResponse.put("err_msg", ex.getMessage());
            }

            if (!__foundByCondition) {
                try {
                    ResultSet __rsData2;
                    __rsData2 = __routine._excute(__QueryList.get(1), null);
                    //System.out.println(__QueryList.get(1));
                    while (__rsData2.next()) {
                        __foundPrice = true;
                        __foundByCondition = true;
                        tmpList.put("price1", __rsData2.getString("sale_price1"));
                        tmpList.put("price2", __rsData2.getString("sale_price2"));
                        tmpList.put("price", __rsData2.getString("sale_price2"));
                        tmpList.put("mode", __rsData2.getString("price_mode"));
                        tmpList.put("roworder", __rsData2.getString("price_mode"));
                        tmpList.put("query", __QueryList.get(1));
                        tmpList.put("type", "2");
                    }
                    __rsData2.close();
                } catch (SQLException ex) {
                    //ex.printStackTrace();
                    __objResponse.put("err_msg", ex.getMessage());
                }
            }

            if (!__foundByCondition) {
                try {
                    ResultSet __rsData2;
                    __rsData2 = __routine._excute(__QueryList.get(2), null);
                    // System.out.println(__QueryList.get(2));
                    while (__rsData2.next()) {
                        __foundPrice = true;
                        __foundByCondition = true;
                        tmpList.put("price1", __rsData2.getString("sale_price1"));
                        tmpList.put("price2", __rsData2.getString("sale_price2"));
                        tmpList.put("price", __rsData2.getString("sale_price2"));
                        tmpList.put("mode", __rsData2.getString("price_mode"));
                        tmpList.put("roworder", __rsData2.getString("price_mode"));
                        tmpList.put("query", __QueryList.get(2));
                        tmpList.put("type", "3");
                    }
                    __rsData2.close();
                } catch (SQLException ex) {
                    //ex.printStackTrace();
                    __objResponse.put("err_msg", ex.getMessage());
                }
            }

            if (!__foundByCondition) {
                try {
                    ResultSet __rsData2;
                    __rsData2 = __routine._excute(__QueryList.get(3), null);
                    // System.out.println(__QueryList.get(3));
                    while (__rsData2.next()) {
                        __foundPrice = true;
                        __foundByCondition = true;
                        tmpList.put("price1", __rsData2.getString("sale_price1"));
                        tmpList.put("price2", __rsData2.getString("sale_price2"));
                        tmpList.put("price", __rsData2.getString("sale_price2"));
                        tmpList.put("mode", __rsData2.getString("price_mode"));
                        tmpList.put("roworder", __rsData2.getString("price_mode"));
                        tmpList.put("query", __QueryList.get(3));
                        tmpList.put("type", "3");
                    }
                    __rsData2.close();
                } catch (SQLException ex) {
                    //ex.printStackTrace();
                    __objResponse.put("err_msg", ex.getMessage());
                }
            }

            if (!__foundPrice) {
                try {
                    Integer __priceLevel = 0;
                    ResultSet __rsData2;
                    __rsData2 = __routine._excute(__QueryList.get(4), null);
                    //   System.out.println(__QueryList.get(4));
                    while (__rsData2.next()) {
                        __priceLevel = __rsData2.getInt("price_level");
                    }
                    __rsData2.close();
                    __rsData2 = __routine._excute(__QueryList.get(5), null);
                    //  System.out.println(__QueryList.get(5));
                    while (__rsData2.next()) {
                        __foundPrice = true;
                        String strPriceStandard = __rsData2.getString("price_0");
                        String strFormula = strPriceStandard;
                        switch (__priceLevel) {
                            case 1:
                                strFormula = __rsData2.getString("price_1");
                                break;
                            case 2:
                                strFormula = __rsData2.getString("price_2");
                                break;
                            case 3:
                                strFormula = __rsData2.getString("price_3");
                                break;
                            case 4:
                                strFormula = __rsData2.getString("price_4");
                                break;
                            case 5:
                                strFormula = __rsData2.getString("price_5");
                                break;
                            case 6:
                                strFormula = __rsData2.getString("price_6");
                                break;
                            case 7:
                                strFormula = __rsData2.getString("price_7");
                                break;
                            case 8:
                                strFormula = __rsData2.getString("price_8");
                                break;
                            case 9:
                                strFormula = __rsData2.getString("price_9");
                                break;
                        }

                        String strResultPrice = __myGlobal._calcFormulaPrice(strQTY, strPriceStandard, (strFormula == null ? "" : strFormula));
                        tmpList.put("price", strResultPrice);
                        tmpList.put("price2", strResultPrice);
                        tmpList.put("mode", "6");
                        tmpList.put("roworder", "0");
                        tmpList.put("query", "strFormula " + strFormula);
                        tmpList.put("type", "6");
                    }
                    __rsData2.close();
                } catch (SQLException ex) {
                    //ex.printStackTrace();
                    __objResponse.put("err_msg", ex.getMessage());
                }
            }

            if (!__foundPrice && strBarcode.trim().length() > 0) {
                try {
                    // ค้นหาตามบาร์โค้ด
                    String[] sptBarcode = strBarcode.split(",");
                    JSONArray arrBarcode = new JSONArray();
                    for (String barcode : sptBarcode) {
                        ResultSet __rsData2;
                        //   System.out.println("SELECT price FROM ic_inventory_barcode WHERE barcode='" + barcode + "'");
                        __rsData2 = __routine._excute("SELECT price FROM ic_inventory_barcode WHERE barcode='" + barcode + "'", null);
                        while (__rsData2.next()) {
                            __foundPrice = true;
                            JSONObject objBarcode = new JSONObject();
                            objBarcode.put("price", __rsData2.getString("price"));
                            objBarcode.put("price2", __rsData2.getString("price"));
                            objBarcode.put("mode", "5");
                            objBarcode.put("barcode", barcode);
                            objBarcode.put("roworder", "0");
                            objBarcode.put("type", "5");

                            arrBarcode.put(objBarcode);
                        }
                        __rsData2.close();
                    }
                    tmpList.put("data", arrBarcode);
                } catch (SQLException ex) {
                    //ex.printStackTrace();
                    __objResponse.put("err_msg", ex.getMessage());
                }
            }

            if (!__foundPrice && lastPrice != -1) {
                try {
                    // ราคาขายล่าสุด หาร ราคาขายเฉลี่ย
                    ResultSet __rsData2;
                    __rsData2 = __routine._excute(__QueryList.get(lastPrice), null);
                    //    System.out.println(__QueryList.get(lastPrice));
                    __rsData2.next();
                    while (__rsData2.next()) {
                        __foundPrice = true;
                        Integer _price = __rsData2.getInt("price_exclude_vat");

                        if (strVatType.equals("ภาษีรวมใน") || strVatType.equals("Tax Included")) {
                            _price = _price + (_price * (Integer.parseInt(strVatRate) / 100));
                        }

                        tmpList.put("price2", _price);
                        tmpList.put("mode", "5");
                        tmpList.put("roworder", "0");
                        tmpList.put("query", __QueryList.get(lastPrice));
                        tmpList.put("type", "7");
                    }
                    __rsData2.close();
                } catch (SQLException ex) {
                    //ex.printStackTrace();
                    __objResponse.put("err_msg", ex.getMessage());
                }
            }

            String strPriceStandard = "";

            if (__foundPrice && ic_price_formula_control == 1) {
                try {
                    ResultSet __rsData2;
                    __rsData2 = __routine._excute(__QueryList.get(5), null);
                    //  System.out.println(__QueryList.get(5));
                    while (__rsData2.next()) {
                        strPriceStandard = __rsData2.getString("price_0");
                        tmpList.put("stand_price", strPriceStandard);
                    }
                    __rsData2.close();
                } catch (SQLException ex) {
                    //ex.printStackTrace();
                    __objResponse.put("err_msg", ex.getMessage());
                }
            }

            // หาส่วนลด
            Boolean __foundDiscount = false;
            String __strDefaultDiscount = "";
            try {
                ResultSet __rsData3;
                __rsData3 = __routine._excute(__QueryList.get(7), null);
                // System.out.println(__QueryList.get(7));
                while (__rsData3.next()) {
                    __foundDiscount = true;
                    __strDefaultDiscount = __rsData3.getString("discount");
                    tmpList.put("defaultDiscount", __strDefaultDiscount);
                }
                __rsData3.close();
            } catch (SQLException ex) {
                __objResponse.put("err_msg", ex.getMessage());
            }

            if (!__foundDiscount) {
                try {
                    ResultSet __rsData3;
                    __rsData3 = __routine._excute(__QueryList.get(8), null);
                    //  System.out.println(__QueryList.get(8));
                    while (__rsData3.next()) {
                        __foundDiscount = true;
                        __strDefaultDiscount = __rsData3.getString("discount");
                        tmpList.put("defaultDiscount", __strDefaultDiscount);
                    }
                    __rsData3.close();
                } catch (SQLException ex) {
                    __objResponse.put("err_msg", ex.getMessage());
                }
            }

            // หาส่วนลดต่อไป..
            if (!__foundDiscount) {
                try {
                    ResultSet __rsData3;
                    __rsData3 = __routine._excute(__QueryList.get(9), null);
                    //   System.out.println(__QueryList.get(9));
                    while (__rsData3.next()) {
                        __foundDiscount = true;
                        __strDefaultDiscount = __rsData3.getString("discount");
                        tmpList.put("defaultDiscount", __strDefaultDiscount);
                    }
                    __rsData3.close();
                } catch (SQLException ex) {
                    //ex.printStackTrace();
                    __objResponse.put("err_msg", ex.getMessage());
                }
            }
            __JSONArr.put(tmpList);
            __objResponse.put("success", true);
            __objResponse.put("data", __JSONArr);
        } catch (Exception ex) {
            //ex.printStackTrace();
            __objResponse.put("err_msg", ex.getMessage());
        }
        return Response.ok(String.valueOf(__objResponse), MediaType.APPLICATION_JSON).build();
    }

    public static JSONArray _convertResultSetIntoJSON(ResultSet resultSet) throws Exception {
        JSONArray jsonArray = new JSONArray();
        while (resultSet.next()) {
            int total_rows = resultSet.getMetaData().getColumnCount();
            JSONObject obj = new JSONObject();
            for (int i = 0; i < total_rows; i++) {
                String columnName = resultSet.getMetaData().getColumnLabel(i + 1).toLowerCase();
                Object columnValue = resultSet.getObject(i + 1);
                // if value in DB is null, then we set it to default value
                if (columnValue == null) {
                    columnValue = "null";
                }
                /*
                Next if block is a hack. In case when in db we have values like price and price1 there's a bug in jdbc - 
                both this names are getting stored as price in ResulSet. Therefore when we store second column value,
                we overwrite original value of price. To avoid that, i simply add 1 to be consistent with DB.
                 */
                if (obj.has(columnName)) {
                    columnName += "1";
                }
                obj.put(columnName, columnValue);
            }
            jsonArray.put(obj);
        }
        return jsonArray;
    }

}
