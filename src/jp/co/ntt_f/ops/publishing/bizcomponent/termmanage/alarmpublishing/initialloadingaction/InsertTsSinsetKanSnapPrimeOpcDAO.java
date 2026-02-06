package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionIdConstants;

/**
 * <p>[概 要] 自OPC対象設定用新設中設備監視設定スナップ登録処理を行います。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2005/12/13 CWK2-0290PT 対応。
 *            2006/12/20 v2_2-20 変更
 *            2017/12/26 CWIII-0561SI 修正</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 笹本 雅也
 * @author 2006/12/20 山田 直樹 v2_2-20変更
 * @author 2017/12/26 田頭 翼 CWIII-0561SI 修正
 * @see AbstractInsertDAO
 */
public final class InsertTsSinsetKanSnapPrimeOpcDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InsertTsSinsetKanSnapPrimeOpcDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "自OPC対象設定用新設中設備監視設定スナップ登録処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "InsertTsSinsetKanSnapPrimeOpcDAO");

    /**
     * 更新用ユーザIDです。
     */
    private String insertUserId = PublishingFunctionIdConstants.LOADER_ACTION;

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(InsertTsSinsetKanSnapPrimeOpcDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
     public InsertTsSinsetKanSnapPrimeOpcDAO(String newUserId) {
         super(FUNCTION_NAME, newUserId);
     }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ibo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject ibo) {

        InitialLoadingBO bo = (InitialLoadingBO)ibo;

        StringBuffer sb = new StringBuffer();

        sb.append("INSERT ");
        sb.append(HINT + " ");
        sb.append("INTO ");
        //v2_2-20変更行
        //sb.append("E_TS_SIN_SET_KAN_SNAP ");
        sb.append("E_TS_SIN_SET_KAN_SNAPS22 ");

        sb.append("SELECT ");
        sb.append("(A_TS_SIN_SET_KAN_SNAP_ID_SEQ.NEXTVAL), ");
        sb.append("?, ");
        sb.append("AREA.A_BILL_ID, ");
        sb.append("AREA.A_SOTI_ID, ");
        sb.append("AREA.A_SETTEI_CD, ");
        sb.append("SYSDATE, ");
        sb.append("? ");
        sb.append("FROM ");
        //v2_2-20変更行
        //sb.append("E_TS_SIN_SET_KAN AREA INNER JOIN ");
        // CWIII-0561 追加行
        sb.append(bo.getUseSchemaName());
        sb.append("E_TS_SIN_SET_KANS22 AREA INNER JOIN ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_KIKIBILL BILL ");
        sb.append("ON ");
        sb.append("AREA.A_TERM_ID = ? AND ");
        sb.append("AREA.A_USERKBN_CD = ? AND ");
        sb.append("BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("AREA.A_BILL_ID = BILL.A_BILL_ID ");

        return sb.toString();
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param ibo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps,
            IBusinessObject ibo) throws SQLException {

        InitialLoadingBO param = (InitialLoadingBO)ibo;

        int index = 1;
        ps.setString(index++, param.getTermId());
        ps.setString(index++, insertUserId);
        ps.setString(index++, param.getTermId());
        ps.setInt(index++, param.getUserkbnCd());

        return ps;
    }

}

/*
 * $Log: InsertTsSinsetKanSnapPrimeOpcDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */