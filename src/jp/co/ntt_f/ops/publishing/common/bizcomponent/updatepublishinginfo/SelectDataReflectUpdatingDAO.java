package jp.co.ntt_f.ops.publishing.common.bizcomponent.updatepublishinginfo;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.DataSaStsConstants;
import jp.co.ntt_f.ops.common.constants.DataSakbnCdConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
// CWIII-0657 行修正
//import jp.co.ntt_f.ops.publishing.common.services.db.AbstractDblinkSelectDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractDblinkSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] データ反映中検索（災対・情報表示・お客様監視・お客様端末）です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] CWK2-0169MA 対応により追加。</p>
 *            2007/06/21 故障管理ID:0000241 対応</p>
 *            2017/01/23 CWIII-0657 変更</p>
 * <p>Copyright(c) 2006,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 2006/09/07 西田 淳 初版
 * @author 2007/06/21 大久保 彰 故障管理ID:0000241 対応</p>
 * @author 2017/01/23 飯島 健一 CWIII-0657 変更
 * @see AbstractDblinkSelectDAO
 */
public class SelectDataReflectUpdatingDAO extends AbstractDblinkSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "データ反映中検索（災対・情報表示・お客様監視・お客様端末）";

    /**
     * DAO名です。
     */
    private static final String DAO_NAME = "SelectDataReflectUpdatingDAO";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SelectDataReflectUpdatingDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public SelectDataReflectUpdatingDAO(String newFunctionName, String newUserId) {
         super(newFunctionName, newUserId);
     }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        DataReflectJudgeBO param = (DataReflectJudgeBO)bo;
        StringBuffer sb = new StringBuffer();
        sb.append("SELECT ");
        sb.append(DBUtil.createSelHint("USE_CONCAT INDEX_SS(A E_DATA_SAKUSEI_N3 ) INDEX(B E_DATA_SA_EVENT_N1) INDEX(C E_KIKIBILL_N1) USE_NL(A B C)", DAO_NAME));
        sb.append(" COUNT(A.A_DATA_SAKUSEI_ID) DATA_COUNT ");
        sb.append(" FROM ");
        if (param.getDbLinkUseFlg()) {
            sb.append("E_DATA_SAKUSEI");
            sb.append(getDblinkName() + " A, ");
            sb.append("E_DATA_SA_EVENT");
            sb.append(getDblinkName() + " B, ");
            sb.append("E_KIKIBILL");
            sb.append(getDblinkName() + " C ");
        } else {
            sb.append(param.getSchema() + "E_DATA_SAKUSEI A, ");
            sb.append(param.getSchema() + "E_DATA_SA_EVENT B, ");
            sb.append(param.getSchema() + "E_KIKIBILL C ");
        }
        sb.append(" WHERE A.A_DATA_SAKUSEI_ID = B.A_DATA_SAKUSEI_ID ");
        sb.append(" AND B.A_BILL_ID = C.A_BILL_ID ");
        if (param.getOpportunity() == DataReflectJudgeBO.Opportunity.START) {
            sb.append(" AND A.A_DATA_SA_STS = " + DataSaStsConstants.DATA_UPD_DURING);
        } else {
            sb.append(" AND (A.A_DATA_SA_STS = " + DataSaStsConstants.DATA_UPD_DURING);
            sb.append(" OR (A.A_DATA_SA_STS = " + DataSaStsConstants.NORMAL_END);
            sb.append(" AND A.A_REC_TIMESTAMP >= ?)) ");
        }
        sb.append(" AND B.A_DATA_SAKBN_CD IN(");
        sb.append(DataSakbnCdConstants.DEL_SIRU + ", ");
        sb.append(DataSakbnCdConstants.ADD_SIRU + ", ");
        sb.append(DataSakbnCdConstants.DEL_MONITOREQUIP + ", ");
        sb.append(DataSakbnCdConstants.ADD_MONITOREQUIP + ", ");
        sb.append(DataSakbnCdConstants.ADD_INFOTRANSEQUIPUNIT + ", ");
        sb.append(DataSakbnCdConstants.ADD_INFOTRANSEQUIP + ", ");
        sb.append(DataSakbnCdConstants.ADD_CENTERCONNECTEQUIP + ", ");
        sb.append(DataSakbnCdConstants.DEL_INFOTRANSEQUIP + ", ");
        sb.append(DataSakbnCdConstants.DEL_CENTERCONNECTEQUIP + ", ");
        // 故障管理ID:0000241 変更開始
        //sb.append(DataSakbnCdConstants.DEL_INFOTRANSEQUIPUNIT + ") ");
        sb.append(DataSakbnCdConstants.DEL_INFOTRANSEQUIPUNIT + ", ");
        sb.append(DataSakbnCdConstants.DEL_SNMPEQUIP + ", ");
        sb.append(DataSakbnCdConstants.ADD_SNMPEQUIP + ") ");
        // 故障管理ID:0000241 変更終了
        sb.append(" AND C.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        if (param.getUserBO().getSitenCd() > 0) {
            sb.append(" AND C.A_SITEN_CD = ? ");
            if (param.getUserBO().getEigyoCd() > 0) {
                sb.append(" AND C.A_EIGYO_CD = ? ");
                if (param.getUserBO().getScCd() > 0) {
                    sb.append(" AND C.A_SC_CD = ? ");
                }
            }
        }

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
        DataReflectJudgeBO param = (DataReflectJudgeBO)ibo;
        int index = 1;
        if (param.getOpportunity() != DataReflectJudgeBO.Opportunity.START) {
            ps.setTimestamp(index++, param.getStartTimestamp());
        }
        if (param.getUserBO().getSitenCd() > 0) {
            ps.setInt(index++, param.getUserBO().getSitenCd());
            if (param.getUserBO().getEigyoCd() > 0) {
                ps.setInt(index++, param.getUserBO().getEigyoCd());
                if (param.getUserBO().getScCd() > 0) {
                    ps.setInt(index++, param.getUserBO().getScCd());
                }
            }
        }
        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {
        List list = new ArrayList();
        ResultSetWrap rsw = new ResultSetWrap(rs);
        while (rs.next()) {
            Integer row = rsw.getIntegerClass("DATA_COUNT");
            list.add(row);
        }
        return list;
    }
}

/*
 * $Log$
 */