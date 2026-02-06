package jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] コンボボックス連動処理においてフロア情報を取得するビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平野 学
 */
public class SComFloorDataBC extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComFloorDataBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名を格納し、返却します。
     */
    private static final String FUNCTION_NAME = "コンボボックス連動処理のフロア情報取得";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SComFloorDataBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     */
    public SComFloorDataBC(BusinessComponentContext componentContext) {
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
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("SComFloorDataBC#doMain is CALLED");
        }
        try {
            // パラメータの取得
            SComFloorDataBO req = (SComFloorDataBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);

            // コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // このビジネスコンポーネントからの返却用BOの作成
            SComFloorDataBO res = new SComFloorDataBO(req);
            res.setSitenCd(req.getSitenCd());
            res.setEigyoCd(req.getEigyoCd());
            res.setScCd(req.getScCd());
            res.setBillId(req.getBillId());
            res.setFloorCd(req.getFloorCd());
            res.setSoutiId(req.getSoutiId());

            if (MHH.isDebug()) {
                MHH.debug("res:" + res.toString());
            }

            res = setFloors(conn, res);

            // BusinessComponentContextにBOを登録します。
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
            if (MHH.isDebug()) {
                MHH.debug("SComFloorDataBC#doMain:res=" + res.toString());
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

    }

    /**
     * <p>[概 要] フロア情報（監視装置）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param req 返却用メッセージオブジェクト
     * @return 返却用メッセージオブジェクト
     * @throws SQLException DB操作失敗時
     */
    private SComFloorDataBO getEquipFloor(DBConnection conn, SComFloorDataBO req) throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("SComEquipDataBO#getEquipFloor is CALLED");
        }

        // 検索実行
        SComEquipFloorDAO dao = new SComEquipFloorDAO();
        SComFloorDataBO equipFloor = dao.getResult(conn, req);

        return equipFloor;
    }

    /**
     * <p>[概 要] フロア情報（センタ接続装置）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param req 返却用メッセージオブジェクト
     * @return 返却用メッセージオブジェクト
     * @throws SQLException DB操作失敗時
     */
    private SComFloorDataBO getCenterConnectFloor(DBConnection conn, SComFloorDataBO req) throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("SComEquipDataBO#getCenterConnectFloor is CALLED");
        }

        // 検索実行
        SComCenterConnectFloorDAO dao = new SComCenterConnectFloorDAO();
        SComFloorDataBO centerConnectFloor = dao.getResult(conn, req);

        return centerConnectFloor;
    }

    /**
     * <p>[概 要] フロア情報(情報転送装置)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクションオブジェクト
     * @param req 返却用メッセージオブジェクト
     * @return 返却用メッセージオブジェクト
     * @throws SQLException DB操作失敗時
     */
    private SComFloorDataBO getInfoTransFloor(DBConnection conn, SComFloorDataBO req) throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("SComEquipDataBO#getInfoTransFloor is CALLED");
        }

        // 検索実行
        SComInfoTransFloorDAO dao = new SComInfoTransFloorDAO();
        SComFloorDataBO infoTransFloor = dao.getResult(conn, req);

        return infoTransFloor;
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
    private SComFloorDataBO getInfoTransUnitFloor(DBConnection conn, SComFloorDataBO req) throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("SComEquipDataBO#getInfoTransUnit is CALLED");
        }

        // 検索実行
        SComInfoTransUnitFloorDAO dao = new SComInfoTransUnitFloorDAO();
        SComFloorDataBO infoTransUnit = dao.getResult(conn, req);

        return infoTransUnit;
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
    private SComFloorDataBO getBkupREFloor(DBConnection conn, SComFloorDataBO req) throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("SComEquipDataBO#getBkupRe is CALLED");
        }

        // 検索実行
        SComBkupREFloorDAO dao = new SComBkupREFloorDAO();
        SComFloorDataBO equipData = dao.getResult(conn, req);

        return equipData;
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
    private SComFloorDataBO setFloors(DBConnection conn,
            SComFloorDataBO res) throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("SComEquipDataBC#setFloors is CALLED");
        }

        // 監視装置の検索実行
        res = getEquipFloor(conn, res);
        // センタ接続装置の検索実行
        res = getCenterConnectFloor(conn, res);
        // 情報転送装置の検索実行
        res = getInfoTransFloor(conn, res);
        // 情報転送ユニット装置の検索実行
        res = getInfoTransUnitFloor(conn, res);
        // 簡易ＲＥの検索実行
        res = getBkupREFloor(conn, res);

        return res;
    }
}

/*
 * $Log: SComFloorDataBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
