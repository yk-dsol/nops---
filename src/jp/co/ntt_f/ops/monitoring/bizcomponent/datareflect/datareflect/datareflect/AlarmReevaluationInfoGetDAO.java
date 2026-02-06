package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.constants.DataSakbnCdConstants;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.alarmreevaluation.DataReflectUdpEventGetBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 警報再評価処理、業務規制電文生成処理において
 *            データ反映更新イベントテーブルの情報を取得するクラスです。</p>
 * <p>[詳 細] E_DATA_SA_EVENTテーブル検索クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/09/12 CWK2-0034 MA 対応。</p>
 *            2007/06/21 故障管理ID:0000241 対応</p>
 *            2010/04/09 故障管理ID:0000550 対応。
 *            2017/06/15 III-V1-4 対応。</p>
 * <p>Copyright(c) 2005, 2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 中村 哲也
 * @author 2006/09/12 津崎 真一 CWK2-0034 MA 対応
 * @author 2007/06/21 大久保 彰 故障管理ID:0000241 対応</p>
 * @author 2010/04/09 方 頴慧 故障管理ID:0000550 修正
 * @author 2017/06/15 小池 弘幸 III-V1-4 変更
 */
final class AlarmReevaluationInfoGetDAO extends AbstractSchemaDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmReevaluationInfoGetDAO.java,v 1.2 2017/06/20 04:33:11 h-koike Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報再評価処理データ反映更新イベント検索機能";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(AlarmReevaluationInfoGetDAO.class);

    //  故障管理ID:0000241 変更開始
    ///**
    // * ヒント句です。
    // */
    //private static final String HINT = DBUtil.createSelHint("", "AlarmReevaluationInfoGetDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint(
    		"INDEX(E_DATA_SA_EVENT E_DATA_SA_EVENT_N1)", "AlarmReevaluationInfoGetDAO");
    //  故障管理ID:0000241 変更終了
    
    /**
     * データ反映区分CDのIN句条件2です。
     */
    private static final String CASE_DATA_SA_IN_2 =
         "("
        + DataSakbnCdConstants.DEL_ALARM + ","
        + DataSakbnCdConstants.DEL_TIMETHRHLDALARM + ","
        + DataSakbnCdConstants.ADD_ENGINE + ","
        + DataSakbnCdConstants.DEL_MONITOREQUIP + ","
        + DataSakbnCdConstants.DEL_INFOTRANSEQUIP + ","
        + DataSakbnCdConstants.DEL_BKUPRERECEPT + ","
        + DataSakbnCdConstants.DEL_SIRU + ","
// CWK2-0034MA 削除行
        //+ DataSakbnCdConstants.UPD_POWERFAILMASKFLAG + ","
        + DataSakbnCdConstants.DEL_INFOTRANSEQUIPUNIT + ","
        + DataSakbnCdConstants.DEL_CENTERCONNECTEQUIP + ","
        // 故障管理ID:0000241 変更開始
        //+ DataSakbnCdConstants.SET_ENGINE_BILLTREE
        + DataSakbnCdConstants.SET_ENGINE_BILLTREE + ","
        // 故障管理ID:0000550 変更開始
        //+ DataSakbnCdConstants.DEL_SNMPEQUIP
        // 故障管理ID:0000241 変更終了
        + DataSakbnCdConstants.DEL_SNMPEQUIP + ","
        + DataSakbnCdConstants.DEL_BILL
        // 故障管理ID:0000550 変更終了
		+ ")";

    /**
     * データ反映区分CDのIN句条件3です。
     */
    private static final String CASE_DATA_SA_IN_3 =
         "("
        + DataSakbnCdConstants.UPD_UDGENALARM_CHIKI + ","
        + DataSakbnCdConstants.UPD_UDGENALARM_MONITOREQUIP + ","
        + DataSakbnCdConstants.UPD_UDGENALARM_INFOTRANSEQUIPUNIT + ","
        + DataSakbnCdConstants.UPD_UDGENALARM_INFOTRANSEQUIP + ","
        + DataSakbnCdConstants.UPD_UDGENALARM_CENTERCONNECTEQUIP + ","
        + DataSakbnCdConstants.UPD_UDGENALARM_BILL + ","
        + DataSakbnCdConstants.UPD_UDGENALARM_SIRU + ","
        + DataSakbnCdConstants.ADD_MONITOREQUIP + ","
        + DataSakbnCdConstants.ADD_INFOTRANSEQUIPUNIT + ","
        + DataSakbnCdConstants.ADD_INFOTRANSEQUIP + ","
        + DataSakbnCdConstants.ADD_CENTERCONNECTEQUIP + ","
        + DataSakbnCdConstants.ADD_BKUPRERECEPT + ","
        + DataSakbnCdConstants.ADD_BILL + ","
// CWK2-0034MA 追加行
        + DataSakbnCdConstants.ADD_TIMETHRHLDALARM + ","
        // 故障管理ID:0000241 変更開始
        //+ DataSakbnCdConstants.ADD_SIRU
        + DataSakbnCdConstants.ADD_SIRU + ","
        + DataSakbnCdConstants.ADD_SNMPEQUIP
        // 故障管理ID:0000241 変更終了
        + ")";

    /**
     * 検索用の SQL 文です。
     */
    private String selectSql;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param userId ユーザID
     */
    public AlarmReevaluationInfoGetDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("SELECT ");
        bf.append(HINT + " ");
        bf.append   ("A_DATA_SAKUSEI_ID, ");
        bf.append   ("A_DATA_SA_ID, ");
        bf.append   ("A_KANSI_IRAI_ID, ");
        bf.append   ("A_DATA_SASBT_CD, ");
        bf.append   ("A_DATA_SATBL_ID, ");
        bf.append   ("A_DATA_SAKBN_CD, ");
        bf.append   ("A_BILL_ID, ");
        bf.append   ("A_XFER_ID, ");
        bf.append   ("A_SOTI_ID, ");
        bf.append   ("A_KEIHOU_CD, ");
        bf.append   ("A_KEIHOUSBT_CD, ");
        bf.append   ("A_KEIHO_SIBT_CD, ");
        bf.append   ("A_KEIHO_SIST_CD, ");
        bf.append   ("A_REC_TIMESTAMP, ");
        bf.append   ("A_REC_UPDATE_ID ");
        bf.append("FROM ");
        bf.append   (concatKanshiSchemaNm("E_DATA_SA_EVENT "));
        bf.append("WHERE ");
        bf.append   ("A_DATA_SAKUSEI_ID = ? AND ");     // データ作成要求管理ＩＤ
        bf.append   ("A_DATA_SAKBN_CD IN ");            // データ反映区分コードＩＤ
        selectSql = bf.toString();
    }

    /**
     * <p>[概 要] 検索処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/15 III-V1-4 変更</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 登録件数
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection select(DBConnection conn, IBusinessObject bo)
            throws SQLException {

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        ArrayList lst = new ArrayList();

        AlarmReevaluationCtrlBO dbo = (AlarmReevaluationCtrlBO)bo;

        // 検索に使用する条件を選定します。
        String inJyoken = "";
        if (dbo.getSyoriCd() == AlarmReevaluationCtrlBO.IN_JYOKEN_2) {
            inJyoken = CASE_DATA_SA_IN_2;
            selectSql = selectSql + inJyoken;
            selectSql = selectSql + (" ORDER BY A_DATA_SASBT_CD, A_DATA_SATBL_ID, A_DATA_SAKBN_CD ");

        } else if (dbo.getSyoriCd() == AlarmReevaluationCtrlBO.IN_JYOKEN_3) {
            inJyoken = CASE_DATA_SA_IN_3;
            selectSql = selectSql + inJyoken;
            selectSql = selectSql + (" ORDER BY A_DATA_SASBT_CD, A_DATA_SATBL_ID, A_DATA_SAKBN_CD ");

        }

        if (MHH.isDebug()) {
            MHH.debug("→データ反映区分ＣＤ（ＩＮ句条件）：" + inJyoken);
        }

        try {
            pstmt = conn.prepareStatement(selectSql);
            pstmt.setLong(1, dbo.getDataSakuseiId());    // データ作成要求管理ID

            rs = pstmt.executeQuery();
            ResultSetWrap wrap = new ResultSetWrap(rs);
            int index = 0;
            while (rs.next()) {
                DataReflectUdpEventGetBO row = new DataReflectUdpEventGetBO((DataSakuseiBO)bo);

                row.setDataSasbtCd(rs.getInt("A_DATA_SASBT_CD"));
                row.setDtRfDataSatblId(rs.getString("A_DATA_SATBL_ID"));
                row.setDataSakbnCd(wrap.getIntNull("A_DATA_SAKBN_CD"));
                row.setBillId(rs.getString("A_BILL_ID"));
                row.setXferId(rs.getString("A_XFER_ID"));
                row.setSotiId(rs.getString("A_SOTI_ID"));
                row.setKeihouCd(wrap.getIntNull("A_KEIHOU_CD"));
                row.setKeihousbtCd(wrap.getIntNull("A_KEIHOUSBT_CD"));
                row.setKeihoSibtCd(wrap.getIntNull("A_KEIHO_SIBT_CD"));
                row.setKeihoSistCd(wrap.getIntNull("A_KEIHO_SIST_CD"));

                if (MHH.isDebug()) {
                    MHH.debug("→☆" + (index + 1) + "件目");
                    MHH.debug("→データ作成識別ＣＤ：" + row.getDataSasbtCd());
                    MHH.debug("→データ作成対象ＩＤ：" + row.getDtRfDataSatblId());
                    MHH.debug("→データ反映区分ＣＤ：" + row.getDataSakbnCd());
                    MHH.debug("→ビルＩＤ          ：" + row.getBillId());
                    MHH.debug("→情報転送装置ＩＤ  ：" + row.getXferId());
                    MHH.debug("→監視装置ＩＤ      ：" + row.getSotiId());
                    MHH.debug("→警報内容ＣＤ      ：" + row.getKeihouCd());
                    MHH.debug("→警報種別ＣＤ      ：" + row.getKeihousbtCd());
                    MHH.debug("→警報識別ＣＤ      ：" + row.getKeihoSibtCd());
                    MHH.debug("→警報識別詳細ＣＤ  ：" + row.getKeihoSistCd());

                }

                lst.add(row);
                index++;
            }

        } finally {
            //III-V1-4 対応 追加開始
            if(rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
            //III-V1-4 対応 追加終了
            if (pstmt != null) {
                try {
                    pstmt.close();

                    // 結果件数を格納します。
                    if (dbo.getSyoriCd() == AlarmReevaluationCtrlBO.IN_JYOKEN_2) {
                        dbo.setResJyoken2(lst.size());
                    } else if (dbo.getSyoriCd() == AlarmReevaluationCtrlBO.IN_JYOKEN_3) {
                        dbo.setResJyoken3(lst.size());
                    }

                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
        }
        return lst;
    }

}

/*
 * $Log: AlarmReevaluationInfoGetDAO.java,v $
 * Revision 1.2  2017/06/20 04:33:11  h-koike
 * III-V1-4 APポーティング：コーディング完了
 *
 */
