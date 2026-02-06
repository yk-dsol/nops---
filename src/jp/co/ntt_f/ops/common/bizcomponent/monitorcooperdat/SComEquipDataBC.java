package jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.TaiouSotiSbtCdConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] コンボボックス連動処理において監視装置情報を取得するビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平野 学
 */
public class SComEquipDataBC extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComEquipDataBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名を格納し、返却します。
     */
    private static final String FUNCTION_NAME = "コンボボックス連動処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SComEquipDataBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     */
    public SComEquipDataBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] 実行機能名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }

    /**
     * <p>[概 要] 監視装置情報検索を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context リクエストオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException  コンポーネント実行例外
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("### start:監視装置情報検索 SComEquipDataBO");
        }
        try {
            // パラメータの取得
            SComEquipDataBO req = (SComEquipDataBO) context
                    .get(ICsMessage.REQUEST_MESSAGE_KEY);
            if (MHH.isDebug()) {
                MHH.debug("### req:" + req.toString());
            }

            // コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // このビジネスコンポーネントからの返却用BOの作成
            SComEquipDataBO res = new SComEquipDataBO(req);
            res.setSitenCd(req.getSitenCd());
            res.setEigyoCd(req.getEigyoCd());
            res.setScCd(req.getScCd());
            res.setBillId(req.getBillId());
            res.setFloorCd(req.getFloorCd());
            res.setSoutiId(req.getSoutiId());

            if (MHH.isDebug()) {
                MHH.debug("### res:" + res.toString());
            }

            // 監視装置ＩＤの設定状態による処理の分岐
            String soutiId = req.getSoutiId();
            if (soutiId == null) {
                res = setEquips(conn, res);
            } else {
                res = searchEquips(conn, res);
            }

            // BusinessComponentContextにBOを登録します。
            if (MHH.isDebug()) {
                MHH.debug("### res:" + res.toString());
            }
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        if (MHH.isDebug()) {
            MHH.debug("### end  :監視装置情報検索 SComEquipDataBO");
        }
    }

    /**
     * <p>[概 要] 監視装置情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param req 返却用メッセージオブジェクト
     * @return 返却用メッセージオブジェクト
     * @throws SQLException DB操作失敗時
     */
    private SComEquipDataBO getKansiSouti(DBConnection conn, SComEquipDataBO req) throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("### getKansiSouti");
        }

        // 検索実行
        SComEquipDataDAO dao = new SComEquipDataDAO();
        SComEquipDataBO equipData = dao.getResult(conn, req);

        return equipData;
    }
    /**
     * <p>[概 要] センタ接続装置情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param req 返却用メッセージオブジェクト
     * @return 返却用メッセージオブジェクト
     * @throws SQLException DB操作失敗時
     */
    private SComEquipDataBO getCenterConnect(DBConnection conn, SComEquipDataBO req) throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("### getCenterConnect");
        }

        // 検索実行
        SComCenterConnectDataDAO dao = new SComCenterConnectDataDAO();
        SComEquipDataBO equipData = dao.getResult(conn, req);

        return equipData;
    }
    /**
     * <p>[概 要] 情報転送装置情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param req 返却用メッセージオブジェクト
     * @return 返却用メッセージオブジェクト
     * @throws SQLException DB操作失敗時
     */
    private SComEquipDataBO getInfoTrans(DBConnection conn, SComEquipDataBO req) throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("### getInfoTrans");
        }

        // 検索実行
        SComInfoTransDataDAO dao = new SComInfoTransDataDAO();
        SComEquipDataBO equipData = dao.getResult(conn, req);

        return equipData;
    }

    /**
     * <p>[概 要] 情報転送装置ユニット情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param req 返却用メッセージオブジェクト
     * @return 返却用メッセージオブジェクト
     * @throws SQLException DB操作失敗時
     */
    private SComEquipDataBO getInfoTransUnit(DBConnection conn, SComEquipDataBO req) throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("### getInfoTransUnit");
        }

        // 検索実行
        SComInfoTransUnitDataDAO dao = new SComInfoTransUnitDataDAO();
        SComEquipDataBO equipData = dao.getResult(conn, req);

        return equipData;
    }

    /**
     * <p>[概 要] 簡易ＲＥ情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param req 返却用メッセージオブジェクト
     * @return 返却用メッセージオブジェクト
     * @throws SQLException DB操作失敗時
     */
    private SComEquipDataBO getBkupRE(DBConnection conn, SComEquipDataBO req) throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("### getBkupRE");
        }

        // 検索実行
        SComBkupREDataDAO dao = new SComBkupREDataDAO();
        SComEquipDataBO equipData = dao.getResult(conn, req);

        return equipData;
    }

    /**
     * <p>[概 要] 装置の重複を取り除きます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param res 返却用メッセージオブジェクト
     * @return 返却用メッセージオブジェクト
     */
    private SComEquipDataBO getUniqueData(SComEquipDataBO res) {

        if (MHH.isDebug()) {
            MHH.debug("### getUniqueData");
        }

        // 重複データ削除用です。
        ArrayList list1 = null;
        ArrayList list2 = null;
        HashMap map1 = null;
        HashMap map2 = null;
        HashMap map3 = null;
        HashMap map4 = null;
        String code1 = null;
        String code2 = null;
        String code3 = null;
        String code4 = null;
        boolean flg = false;

        // 結果のリストを取得します。
        list1 = (ArrayList)res.getResult();
        // 重複していない新規リストです。
        list2 = new ArrayList();

        if (MHH.isDebug()) {
            MHH.debug("重複除外前 = " + list1);
        }

        for (int i = 0; i < list1.size(); i++) {
            map1 = (HashMap) list1.get(i);
            code1 = null;
            if (map1.get(SComEquipDataBO.SOUTI_ID) != null) {
                code1 = map1.get(SComEquipDataBO.SOUTI_ID).toString();
                flg = false;
                for (int j = 0; j < list2.size(); j++) {
                    map2 = (HashMap) list2.get(j);
                    code2 = null;
                    if (map2.get(SComEquipDataBO.SOUTI_ID) != null) {
                        code2 = map2.get(SComEquipDataBO.SOUTI_ID).toString();
                        if (code1.equals(code2)) {
                            flg = true;
                            break;
                        }
                    }
                }
                if (!flg) {
                    list2.add(map1);
                }
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("重複除外後 = " + list2);
        }

        for (int i = 0; i < list2.size() - i; i++) {
            for (int j = 1; j < list2.size(); j++) {
                map3 = (HashMap)list2.get(j - 1);
                //検索キーを取り出します。
                code3 = map3.get(SComEquipDataBO.SOUTI_ID).toString().trim();

                map4 = (HashMap)list2.get(j);
                //検索先のキーを取り出します。
                code4 = map4.get(SComEquipDataBO.SOUTI_ID).toString().trim();

                if (code3.compareTo(code4) > 0) {
                    list2.set(j - 1, map4);
                    list2.set(j, map3);
                }
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("ソート後 = " + list2);
        }


        // 重複を除いた結果を返却値に設定します。
        res.setResult(list2);

        return res;
    }

    /**
     * <p>[概 要] 監視装置情報を５つのテーブルから取得し、返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @return 返却用メッセージオブジェクト
     * @throws SQLException DB操作失敗時
     */
    private SComEquipDataBO setEquips(DBConnection conn,
            SComEquipDataBO res) throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("### setEquips");
        }

        // 監視装置の検索実行
        res = getKansiSouti(conn, res);
        // センタ接続装置の検索実行
        res = getCenterConnect(conn, res);
        // 情報転送装置の検索実行
        res = getInfoTrans(conn, res);
        // 情報転送ユニット装置の検索実行
        res = getInfoTransUnit(conn, res);
        // 簡易ＲＥの検索実行
        res = getBkupRE(conn, res);

        // 装置の重複を取り除きます。
        res = getUniqueData(res);

        return res;
    }

    /**
     * <p>[概 要] 監視装置情報を５つのテーブルから取得し、返却用メッセージにセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param res 返却用メッセージオブジェクト
     * @return 返却用メッセージオブジェクト
     * @throws SQLException DB操作失敗時
     */
    private SComEquipDataBO searchEquips(DBConnection conn,
            SComEquipDataBO res) throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("### searchEquips");
        }

        // 監視装置の検索実行
        res = getKansiSouti(conn, res);
        if (res.getResult() != null
                && res.getResult().size() > 0) {
            res.setTaiouSotisbtCd(TaiouSotiSbtCdConstants.E_SOTI);
            return res;
        }
        // センタ接続装置の検索実行
        res = getCenterConnect(conn, res);
        if (res.getResult() != null
                && res.getResult().size() > 0) {
            res.setTaiouSotisbtCd(TaiouSotiSbtCdConstants.E_CENTER_DIV);
            return res;
        }
        // 情報転送装置の検索実行
        res = getInfoTrans(conn, res);
        if (res.getResult() != null
                && res.getResult().size() > 0) {
            res.setTaiouSotisbtCd(TaiouSotiSbtCdConstants.E_XFER);
            return res;
        }
        // 情報転送ユニット装置の検索実行
        res = getInfoTransUnit(conn, res);
        if (res.getResult() != null
                && res.getResult().size() > 0) {
            res.setTaiouSotisbtCd(TaiouSotiSbtCdConstants.E_XFERUNIT);
            return res;
        }
        // 簡易ＲＥの検索実行
        res = getBkupRE(conn, res);
        if (res.getResult() != null
                && res.getResult().size() > 0) {
            res.setTaiouSotisbtCd(TaiouSotiSbtCdConstants.E_KANNIRE);
            return res;
        }

        res.setTaiouSotisbtCd(TaiouSotiSbtCdConstants.YET);
        return res;
    }
}

/*
 * $Log: SComEquipDataBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
