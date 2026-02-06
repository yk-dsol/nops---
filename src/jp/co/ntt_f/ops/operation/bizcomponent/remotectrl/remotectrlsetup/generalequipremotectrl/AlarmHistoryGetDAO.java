package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.generalequipremotectrl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.BillAlarmDispInfo;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 警報履歴取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/19 CWK2-0184PT2 対応。</p>
 * <p>[履 歴] 2007/01/30 v2_2-15 変更</p>
 * <p>[履 歴] 2008/09/03 故障管理ID:0000529 対応。</p>
 * <p>Copyright(c) 2005,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2006/06/19 伊藤正顕 CWK2-0184 PT2 故障改修
 * @author 2007/01/30 服部 俊平 v2_2-15 変更
 * @author 2008/09/03 原口 雅則 故障管理ID:0000529 対応
 */
public final class AlarmHistoryGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmHistoryGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報履歴取得処理";

    /**
     * ヒント句です。
     */
    //v2_2-15 変更開始
    //private static final String HINT = DBUtil.createSelHint("", "AlarmHistoryGetDAO");
    private static final String HINT = DBUtil.createSelHint(
            "LEADING(A) USE_NL(A B C D) INDEX(A E_KEIHOR_N2) INDEX(B E_SOTI_N1) "
            + "INDEX(C A_SISNKAI_CD_N1) INDEX(D E_MULTIPURP_CODE_N1)"
            , "AlarmHistoryGetDAO");
    //v2_2-15 変更終了


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public AlarmHistoryGetDAO(String userId) {

        super(FUNCTION_NAME, userId);
    }


    /**
     * <p>[概 要] SQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String createSql(IBusinessObject bo) {

        // 前回最終発生日時の取得
        AlarmHistoryGetBO paramBO = (AlarmHistoryGetBO) bo;
        String lastGenDate = paramBO.getLastGenDate();

        // SQLの作成
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
        sql.append(HINT);
        sql.append(" A.A_SOTI_ID AS COLUMN1 ");
        sql.append(",NVL(A.A_FLOOR_NM, '？？？？？') AS COLUMN2 ");
        sql.append(",A.A_FLOOR_CD AS COLUMN3 ");
        sql.append(",NVL(A.A_KEIHOU_NM, '？？？？？？？？？？？？？？？') AS COLUMN4 ");
        sql.append(",A.A_KEIHOU_CD AS COLUMN5 ");
        sql.append(",A.A_KEIHOUSBT_NM AS COLUMN6 ");
        sql.append(",A.A_KEIHOUSBT_CD AS COLUMN7 ");
        sql.append(",A.A_KHAFU_DT AS KHAFU_DT ");
        //CWK2-0184PT2 修正開始
        //sql.append(",TO_CHAR(A.A_KHAFU_DT, 'YYYY/MM/DD HH24:MI') AS COLUMN8 ");
        sql.append(",TO_CHAR(A.A_KHAFU_DT, 'YYYY/MM/DD HH24:MI:SS') AS COLUMN8 ");
        //CWK2-0184PT2 修正終了
        sql.append(",A.A_TAIOUBUNRUI_NM AS COLUMN9 ");
        sql.append(",A.A_TAIOUBUNRUI_CD AS COLUMN10 ");
        sql.append(",A.A_HE_HU_FLG AS COLUMN11 ");
        sql.append(",B.A_SOT_NM1 AS COLUMN12 ");
        sql.append(",B.A_SOT_NM2 AS COLUMN13 ");
        sql.append(",B.A_GOKI AS COLUMN14 ");
        sql.append(",B.A_KIKI_CD AS COLUMN15 ");
        sql.append(",C.A_SISNKAI_CD AS COLUMN16 ");
        sql.append(",C.A_SISNKAI_NM AS COLUMN17 ");
        sql.append(",NVL(D.A_CODE_PROP1, '？？？？') AS COLUMN18 ");
        //v2_2-15 追加行
        sql.append(",A.A_KEIHODT_SBT AS COLUMN19 ");
        sql.append("FROM ");
        sql.append(" E_KEIHOR A ");
        sql.append(",E_SOTI B ");
        sql.append(",E_SISNKAI C ");
        sql.append(",E_MULTIPURP_CODE D ");
        sql.append("WHERE ");
        sql.append("     A.A_BILL_ID = ? ");
        sql.append(" AND A.A_KHAFU_DT > ");

        if (lastGenDate != null) {
            // 実行ボタン最終押下時刻が設定されている場合
            sql.append("TO_DATE(?, 'YYYY/MM/DD HH24:MI:SS') ");

        } else {
            // 実行ボタン最終押下時刻がが設定されていない場合(通常ありえない)
            sql.append("SYSDATE ");
        }

        sql.append(" AND A.A_MB_FLG = " + MbFlgConstants.M);
        sql.append(" AND B.A_SOTI_ID = A.A_SOTI_ID ");
        sql.append(" AND B.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND C.A_SISNKAI_CD = B.A_SISNKAI_CD ");
        sql.append(" AND C.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        //v2_2-15 変更行
        //sql.append(" AND D.A_MULTCODE_ID (+) = " + MultipurpCodeManager.COMMON_ALARM);
        sql.append(" AND D.A_MULTCODE_ID (+) = '" + MultipurpCodeManager.COMMON_ALARM + "'");
        sql.append(" AND D.A_CODE_PROP (+) = A.A_KYOYU_FLG ");
        sql.append(" AND D.A_YUKO_FROM_DT (+) <= SYSDATE ");
        sql.append(" AND D.A_YUKO_END_DT (+) > SYSDATE ");
        sql.append(" ORDER BY ");
        sql.append("  KHAFU_DT DESC ");
        sql.append(" ,COLUMN11 ");
        sql.append(" ,COLUMN3 ");
        sql.append(" ,COLUMN15 ");
        sql.append(" ,COLUMN14 ");
        sql.append(" ,COLUMN7 ");
        sql.append(" ,COLUMN5 ");

        return sql.toString();
    }


    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatementオブジェクト
     * @param bo ビジネスオブジェクト
     * @return PreparedStatementオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
                    throws SQLException {

        AlarmHistoryGetBO paramBO = (AlarmHistoryGetBO) bo;
        String lastGenDate = paramBO.getLastGenDate();

        int index = 0;
        ps.setString(++index, paramBO.getBillId());

        if (lastGenDate != null) {
            // 前回最終発生日時が設定有りの場合
            ps.setString(++index, lastGenDate);
        }

        return ps;
    }


    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs ResultSetオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        List list = new ArrayList();
        if (rs != null) {
            ResultSetWrap rsWrap = new ResultSetWrap(rs);
            while (rsWrap.next()) {
                BillAlarmDispInfo rec = new BillAlarmDispInfo();
                rec.setSotiId(rsWrap.getString("COLUMN1"));
                rec.setFloorNm(rsWrap.getString("COLUMN2"));
                rec.setFloorCd(rsWrap.getIntNull("COLUMN3"));
                rec.setKeihouNm(rsWrap.getString("COLUMN4"));
                rec.setKeihouCd(rsWrap.getIntNull("COLUMN5"));
                rec.setKeihousbtNm(rsWrap.getString("COLUMN6"));
                rec.setKeihousbtCd((rsWrap.getBigDecimal("COLUMN7")).intValue());
                rec.setKhafuDt(rsWrap.getString("COLUMN8"));
                rec.setTaioubunruiNm(rsWrap.getString("COLUMN9"));
                rec.setTaioubunruiCd(rsWrap.getIntNull("COLUMN10"));
                int hehuFlg = (rsWrap.getBigDecimal("COLUMN11")).intValue();
                rec.setHeHuFlg(hehuFlg);
                if (hehuFlg == HeHuFlgConstants.RESTORATION) {
                    // 復旧の場合
                    rec.setHeHuKbn(BillAlarmDispInfo.HEHUKBN_HU);
                } else if (hehuFlg == HeHuFlgConstants.GENERATING) {
                    // 発生の場合
                    rec.setHeHuKbn(BillAlarmDispInfo.HEHUKBN_HE);
                }
                rec.setHeHuFlg(hehuFlg);
                rec.setSotNm1(rsWrap.getString("COLUMN12"));
                rec.setSotNm2(rsWrap.getString("COLUMN13"));
                rec.setGoki((rsWrap.getBigDecimal("COLUMN14")).intValue());
                // 故障管理ID:0000529 修正行
                //rec.setKikiCd((rsWrap.getIntNull("COLUMN15")));
                rec.setKikiCd((rsWrap.getLongNull("COLUMN15")));
                rec.setSisnkaiCd((rsWrap.getBigDecimal("COLUMN16")).intValue());
                rec.setSisnkaiNm(rsWrap.getString("COLUMN17"));
                rec.setCommonFlgNm(rsWrap.getString("COLUMN18"));
                //v2_2-15 追加行
                rec.setKeihodtSbt(rsWrap.getIntNull("COLUMN19"));
                list.add(rec);
            }
        }
        return list;
    }

}

/*
 * $Log: AlarmHistoryGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
