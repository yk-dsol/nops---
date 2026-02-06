package jp.co.ntt_f.ops.operation.bizcomponent.test.systemalarmtest.systemalarmtest;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
// v3_1-56 削除行
//import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.InfoTransEquipInfoBO;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.ServcntInfoBO;
// v3_1-56 削除行
//import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 試験結果取得永続化データアクセスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/4/7 CWK2-0084 SI4 対応。</p>
 * <p>[履 歴] 2007/11/08 v3_1-56 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 * @author 2006/04/07 藤本 薫 CWK2-0084 SI4 バグ修正
 * @author 2007/11/08 原口 雅則 v3_1-56 変更
 */
public class SystemAlarmTestRsltGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmTestRsltGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "試験結果取得";

    /**
     * ヒント句です。
     */
    // v3_1-56 変更開始
    //private static final String HINT = DBUtil.createSelHint("",
    //                "SystemAlarmTestRsltGetDAO");
    private static final String HINT = DBUtil.createSelHint("LEADING(A)"
            + " INDEX(A E_SYS_SIKEN_P)"
            + " INDEX(B E_SITEN_P)"
            + " INDEX(C E_EIGYO_P)"
            + " INDEX(D E_SC_P)"
            + " INDEX(E E_KIKIBILL_P)"
            + " INDEX(F E_MULTIPURP_CODE_N1)"
            + " INDEX(G E_SISNKAI_P)"
            + " INDEX(H E_XFER_P)"
            + " INDEX(I E_MULTIPURP_CODE_N1)"
            + " USER(B C D E F G H I)", "SystemAlarmTestRsltGetDAO");
    // v3_1-56 変更終了

    // v3_1-56 削除開始
    ///**
    // * メッセージ出力変数です。
    // */
    //private static final MessageHandlingHelper MHH = MessageHandlerUtil
    //                .getMessageHandlingHelper(SystemAlarmTestRsltGetDAO.class);
    // v3_1-56 削除終了


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SystemAlarmTestRsltGetDAO(String newUserId) {

        super(FUNCTION_NAME, newUserId);

    }


    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        StringBuffer sb = new StringBuffer();

        sb.append("SELECT ");
        sb.append(HINT);
        sb.append(" A.A_SITEN_CD");
        sb.append(" ,A.A_SITEN_RID");
        sb.append(" ,NVL(B.A_SITEN_NM, '？？？？？') SITEN_NM");
        sb.append(" ,A.A_EIGYO_CD");
        sb.append(" ,A.A_EIGYO_RID");
        sb.append(" ,NVL(C.A_EIGYO_NM, '？？？？？') EIGYO_NM");
        sb.append(" ,A.A_SC_CD");
        sb.append(" ,A.A_SC_RID");
        sb.append(" ,NVL(D.A_SC_NM, '？？？？？？？？？？') SC_NM");
        sb.append(" ,A.A_XFER_ID");
        sb.append(" ,A.A_XFER_RID");
        sb.append(" ,A.A_BILL_ID");
        sb.append(" ,A.A_BILL_RID");
        sb.append(" ,NVL(E.A_BILL_NM, '？？？？？？？？？？？？') BILL_NM");
        sb.append(" ,CASE WHEN E.A_BILL_KNM IS NULL THEN");
        sb.append(" CASE WHEN E.A_BILL_ID IS NULL THEN '？？？？？？？？？？？？？？？？？？？？？？？？？？？？？？'");
        sb.append(" ELSE '－' END");
        sb.append(" ELSE E.A_BILL_KNM END BILL_KNM");
        sb.append(" ,E.A_BLRANK_CD");
        sb.append(" ,CASE WHEN E.A_BILL_ID IS NULL THEN '？'");
        sb.append("  WHEN E.A_BLRANK_CD IS NULL THEN '　'");
        sb.append("  WHEN F.A_CODE_PROP IS NULL THEN '？'");
        sb.append("  ELSE F.A_CODE_PROP_NM END BLRANK_NM");
        sb.append(" ,A.A_SISNKAI_BI_CD");
        sb.append(" ,A.A_SISNKAI_BK_RID");
        sb.append(" ,NVL(G.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') SISNKAI_NM");
        sb.append(" ,A.A_FLOOR_CD");
        sb.append(" ,NVL(A.A_FLOOR_NM, '？？？？？') FLOOR_NM");
        sb.append(" ,H.A_KIKI_CD");
        sb.append(" ,NVL(H.A_XFER_CNM, '？？？？？？？？？？？？？？？') XFER_CNM");
        sb.append(" ,CASE WHEN H.A_XFER_KNM IS NULL THEN");
        sb.append(" CASE WHEN H.A_XFER_ID IS NULL THEN '？？？？？？？？？？？？？？？'");
        sb.append(" ELSE '－' END");
        sb.append(" ELSE H.A_XFER_KNM END XFER_KNM");
        sb.append(" ,H.A_GOKI");
        // v3_1-56 追加開始
        sb.append(" ,H.A_OBLINE_FLG");
        // v3_1-56 追加終了
        sb.append(" ,A.A_SISNKAI_SO_CD");
        sb.append(" ,A.A_SISNKAI_SO_RID");
        sb.append(" ,A.A_SISNJGSH_CD");
        sb.append(" ,A.A_SISNJGSH_RID");
        sb.append(" ,A.A_JYOTAISBT_FLG");
        sb.append(" ,A.A_SIKENKM_CD");
        sb.append(" ,A.A_SIKENKB_CD");
        sb.append(" ,A.A_ERROR_CD");
        sb.append(" ,A.A_SIKEN_YOKYU_DT");
        // v3_1-56 追加開始
        sb.append(" ,A.A_KANNIRE_ID");
        sb.append(" ,I.A_CODE_PROP AS RESBT_CD");
        // v3_1-56 追加終了

        sb.append(" FROM E_SYS_SIKEN A");
        sb.append(" ,E_SITEN B");
        sb.append(" ,E_EIGYO C");
        sb.append(" ,E_SC D");
        sb.append(" ,E_KIKIBILL E");
        sb.append(" ,E_MULTIPURP_CODE F");
        sb.append(" ,E_SISNKAI G");
        sb.append(" ,E_XFER H");
        // v3_1-56 追加開始
        sb.append(" ,E_MULTIPURP_CODE I");
        // v3_1-56 追加終了

        // CWK2-0084 SI4 修正開始
        // sb.append(" WHERE A.A_XFER_ID = ?");
        // sb.append(" AND A.A_SIKEN_YOKYU_DT = TO_DATE(?, 'YYYYMMDDHH24MISS')");
        sb.append(" WHERE A.A_SYTSK_ID = ?");
        // CWK2-0084 SI4 修正終了
        sb.append(" AND B.A_SITEN_RID(+) = A.A_SITEN_RID");
        sb.append(" AND C.A_EIGYO_RID(+) = A.A_EIGYO_RID");
        sb.append(" AND D.A_SC_RID(+) = A.A_SC_RID");
        sb.append(" AND E.A_BILL_RID(+) = A.A_BILL_RID");
        sb.append(" AND F.A_MULTCODE_ID(+) = '");
        sb.append(MultipurpCodeManager.BILL_RANK);
        sb.append("'");
        sb.append(" AND F.A_CODE_PROP(+) = E.A_BLRANK_CD");
        sb.append(" AND F.A_YUKO_FROM_DT(+) <= SYSDATE");
        sb.append(" AND F.A_YUKO_END_DT(+) > SYSDATE");
        sb.append(" AND G.A_SISNKAI_RID(+) = A.A_SISNKAI_BK_RID");
        sb.append(" AND H.A_XFER_RID(+) = A.A_XFER_RID");
        // v3_1-56 追加開始
        sb.append(" AND I.A_MULTCODE_ID(+) = '");
        sb.append(MultipurpCodeManager.TEST_TARGET_RE_SBT);
        sb.append("'");
        sb.append(" AND I.A_CODE_PROP(+) = H.A_RESBT_CD");
        sb.append(" AND I.A_YUKO_FROM_DT(+) <= SYSDATE");
        sb.append(" AND I.A_YUKO_END_DT(+) > SYSDATE");
        // v3_1-56 追加終了

        return sb.toString();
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

        ArrayList list = new ArrayList();

        if (rs != null) {
            ResultSetWrap resultSetWrap = new ResultSetWrap(rs);

            while (rs.next()) {

                SystemAlarmTestRsltSrchRsltBO rec = new SystemAlarmTestRsltSrchRsltBO();

                // サービスセンタ情報を設定
                ServcntInfoBO servcntInfoBO = new ServcntInfoBO();
                servcntInfoBO.setSitenCd(resultSetWrap.getIntNull("A_SITEN_CD"));
                servcntInfoBO.setSitenRid(resultSetWrap.getLongNull("A_SITEN_RID"));
                servcntInfoBO.setSitenNm(resultSetWrap.getString("SITEN_NM"));
                servcntInfoBO.setEigyoCd(resultSetWrap.getIntNull("A_EIGYO_CD"));
                servcntInfoBO.setEigyoRid(resultSetWrap.getLongNull("A_EIGYO_RID"));
                servcntInfoBO.setEigyoNm(resultSetWrap.getString("EIGYO_NM"));
                servcntInfoBO.setScCd(resultSetWrap.getIntNull("A_SC_CD"));
                servcntInfoBO.setScRid(resultSetWrap.getLongNull("A_SC_RID"));
                servcntInfoBO.setScNm(resultSetWrap.getString("SC_NM"));

                rec.setServcntInfoBO(servcntInfoBO);

                // 情報転送装置情報を設定
                InfoTransEquipInfoBO infoTransEquipInfoBO = new InfoTransEquipInfoBO();
                infoTransEquipInfoBO.setXferId(resultSetWrap.getString("A_XFER_ID"));
                infoTransEquipInfoBO.setXferRid(resultSetWrap.getLongNull("A_XFER_RID"));
                infoTransEquipInfoBO.setBillId(resultSetWrap.getString("A_BILL_ID"));
                infoTransEquipInfoBO.setBillRid(resultSetWrap.getLongNull("A_BILL_RID"));
                infoTransEquipInfoBO.setBillNm(resultSetWrap.getString("BILL_NM"));
                infoTransEquipInfoBO.setBillKnm(resultSetWrap.getString("BILL_KNM"));
                infoTransEquipInfoBO.setBlrankCd(resultSetWrap.getIntNull("A_BLRANK_CD"));
                infoTransEquipInfoBO.setBlrankNm(resultSetWrap.getString("BLRANK_NM"));
                infoTransEquipInfoBO.setSisnkaiBiCd(resultSetWrap.getIntNull("A_SISNKAI_BI_CD"));
                infoTransEquipInfoBO.setSisnkaiBiRid(resultSetWrap.getLongNull("A_SISNKAI_BK_RID"));
                infoTransEquipInfoBO.setSisnkaiNm(resultSetWrap.getString("SISNKAI_NM"));
                infoTransEquipInfoBO.setFloorCd(resultSetWrap.getIntNull("A_FLOOR_CD"));
                infoTransEquipInfoBO.setFloorNm(resultSetWrap.getString("FLOOR_NM"));
                infoTransEquipInfoBO.setKikiCd(resultSetWrap.getLongNull("A_KIKI_CD"));
                infoTransEquipInfoBO.setXferCnm(resultSetWrap.getString("XFER_CNM"));
                infoTransEquipInfoBO.setXferKnm(resultSetWrap.getString("XFER_KNM"));
                infoTransEquipInfoBO.setGoki(resultSetWrap.getIntNull("A_GOKI"));
                infoTransEquipInfoBO.setSisnkaiSoCd(resultSetWrap.getIntNull("A_SISNKAI_SO_CD"));
                infoTransEquipInfoBO.setSisnkaiSoRid(resultSetWrap.getLongNull("A_SISNKAI_SO_RID"));
                infoTransEquipInfoBO.setSisnjgshCd(resultSetWrap.getIntNull("A_SISNJGSH_CD"));
                infoTransEquipInfoBO.setSisnjgshRid(resultSetWrap.getLongNull("A_SISNJGSH_RID"));
                // v3_1-56 追加開始
                infoTransEquipInfoBO.setObLineFlg(resultSetWrap.getIntNull("A_OBLINE_FLG"));
                infoTransEquipInfoBO.setKanniReId(resultSetWrap.getString("A_KANNIRE_ID"));
                infoTransEquipInfoBO.setResbtCd(resultSetWrap.getIntNull("RESBT_CD"));
                // v3_1-56 追加終了

                rec.setInfoTransEquipInfoBO(infoTransEquipInfoBO);

                // 状態種別フラグを設定
                rec.setJyotaisbtFlg(resultSetWrap.getIntNull("A_JYOTAISBT_FLG"));

                // 試験結果（Ｍ系）ＣＤを設定
                rec.setSikenkmCd(resultSetWrap.getIntNull("A_SIKENKM_CD"));

                // 試験結果（Ｂ系）ＣＤを設定
                rec.setSikenkbCd(resultSetWrap.getIntNull("A_SIKENKB_CD"));

                // エラーＣＤを設定
                rec.setErrorCd(resultSetWrap.getString("A_ERROR_CD"));

                // 試験要求開始日時を設定
                rec.setSikenYokyuDt(resultSetWrap.getTimestamp("A_SIKEN_YOKYU_DT"));

                list.add(rec);
            }
        }
        return list;
    }


    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] static フィールド SQL の "?" を bo から設定します。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps,
                    IBusinessObject bo) throws SQLException {

        SystemAlarmTestRsltSrchReqBO paramBO = (SystemAlarmTestRsltSrchReqBO) bo;
        int index = 0;
        // CWK2-0084 SI4 削除開始
        // // 情報転送装置ＩＤを設定
        // ps.setString(++index, paramBO.getXferId());

        // 試験要求開始日時を設定
        // SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss");
        // String sikenYokyuDt
        //     = simpleDateFormat.format(new Date(paramBO.getSikenYokyuDt().getTime()));

        // ps.setString(++index, sikenYokyuDt);
        // CWK2-0084 SI4 削除終了

        // CWK2-0084 SI4 追加行
        ps.setLong(++index, paramBO.getSytskId());

        return ps;
    }
}

/*
 * $Log: SystemAlarmTestRsltGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */