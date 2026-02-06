package jp.co.ntt_f.ops.publishing.common.services.util;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;
// CWK2-0169MA 追加行
import java.util.Map;
import java.util.StringTokenizer;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihouKbnConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.publishingconnect.PublishingConnectReqBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.severedestruction.SevereDestructionManager;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termconnect.DeleteUserDAO;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingConstants;

/**
 * <p>[概 要] 配信サーバで使用するユーティリティメソッドコレクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスは static メソッドのみ提供しますが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1</p>
 * <p>[履 歴] 2006/7/3 CWK2-0257PT2 対応。
 *            2006/9/7 CWK2-0169MA 対応。
 *            2017/06/23 III-V1-5-1 変更</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.5 $</p>
 * @author 大藪 有理
 * @author 2006/7/3 戸谷 孝太郎 CWK2-0257PT2 バグ修正
 * @author 2006/9/7 西田 淳 CWK2-0169MA 機能改善
 * @author 2017/06/23 田頭 翼 III-V1-5-1 変更
 */
public final class PublishingUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PublishingUtil.java,v 1.5 2017/06/27 02:03:36 t.tagashira Exp $";

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "PublishingUtil";

    /**
     * ヒント句 (INSERT) です。
     */
    private static final String HINT_INS =
        DBUtil.createInsHintComment(PGNAME);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private PublishingUtil() {
    }

    /**
     * <p>[概 要] 警報種別CDを警報区分CDに変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sbt 警報種別CD
     * @return 警報区分CD
     */
    public static int changeAlarmKind(int sbt) {

        // 警報種別CDが通信異常の場合、警報区分CDの通信異常警報を返す
        if (sbt == KeihouSbtCdConstants.COMM_TROUBLE) {
            return KeihouKbnConstants.COMM_TROUBLE;
        // 警報種別CDが停電の場合、警報区分CDの停電警報を返す
        } else if (sbt == KeihouSbtCdConstants.POWER_FAILURE) {
            return KeihouKbnConstants.POWER_FAILURE;
        // 警報種別CDがSMJ、MJ、MN、STの場合、警報区分CDの故障警報を返す
        } else if (sbt == KeihouSbtCdConstants.SMJ || sbt == KeihouSbtCdConstants.MJ
            || sbt == KeihouSbtCdConstants.MN || sbt == KeihouSbtCdConstants.ST) {
            return KeihouKbnConstants.TROUBLE;
        // 警報種別CDが上記以外の場合、NULL値を返す
        } else {
            return NullValueConstants.INT_NULL;
        }

    }

    /**
     * <p>[概 要] 激甚運用中かどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 激甚運用中なら true、そうでなければ false
     */
    public static boolean isSvreOpretion() {
        SevereDestructionManager manager = SevereDestructionManager.getInstance();
        int gekijinFlg = manager.getGekijinFlg();
        if (gekijinFlg == GekijinFlgConstants.SEVERE_OPERATION
            || gekijinFlg == GekijinFlgConstants.CHANGE_RECEIPT) {
            return true;
        }
        return false;
    }

    /**
     * <p>[概 要] 渡された東西OPC識別CDと逆側の東西OPC識別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param opcSbtCd 東西OPC識別CD
     * @return 東西OPC識別CD
     */
    public static int getReverseOpcSbtCd(int opcSbtCd) {
        if (opcSbtCd == OpsSbtCdConstants.EAST) {
            return OpsSbtCdConstants.WEST;

        } else {
            return OpsSbtCdConstants.EAST;
        }
    }

    /**
     * <p>[概 要] IPアドレスをゼロ埋めして返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ipaddress IPアドレス
     * @return 編集済IPアドレス
     */
    public static String getZeroFillIpaddress(String ipaddress) {

        // トークン編集用バッファ領域
        StringBuffer token;
        // IPアドレス編集用バッファ領域
        StringBuffer sbip = new StringBuffer("");
        // StringTokenizerオブジェクトの生成
        StringTokenizer stip = new StringTokenizer(ipaddress, ".");

        // IPアドレスの編集
        while (stip.hasMoreTokens()) {
            token = new StringBuffer("");
            token.append(stip.nextToken());
            int fillLength = 3 - token.length();

            // トークンの編集
            for (int fillLoop = 0; fillLoop < fillLength; fillLoop++) {
                token.insert(0, "0");
            }

            // ドット編集
            sbip.append(".");
            sbip.append(token.toString());
        }

        // 先頭のドットを削除する
        sbip.deleteCharAt(0);
        return sbip.toString();
    }

    /**
     * <p>[概 要] ユーザに基本監視区域を再登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMessage 要求電文
     * @param conn コネクション
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    public static void remakeUser(PublishingConnectReqBO reqMessage, DBConnection conn)
        throws BusinessComponentException {

        // 実行機能名
        String functionName = "ユーザ再登録処理";

        // DBLINK名
        String dblinkName = "";
        if (reqMessage.getReverseOpcAccessFlg()) {
            // III-V1-5-1 修正開始
            //DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
            //dblinkName = "@" + dscProxy.getEastAndWestDbLinkName();
            dblinkName = "@" + conn.getDbLinkName();
            // III-V1-5-1 修正終了
        }

        try {
            // ユーザの基本監視区域を削除
            DeleteUserDAO delUser = new DeleteUserDAO(functionName, reqMessage.getPersonalUserId());
            delUser.delete(conn, reqMessage);


            // ユーザの基本監視区域を登録
            int[] sitenCd = reqMessage.getSitenCd();
            int[] eigyoCd = reqMessage.getEigyoCd();
            int[] scCd = reqMessage.getScCd();

            // 基本監視区域が任意の場合
            if (sitenCd == null) {
                sitenCd = new int[1];
                sitenCd[0] = PublishingConstants.DB_INT_NULL;

                eigyoCd = new int[1];
                eigyoCd[0] = PublishingConstants.DB_INT_NULL;

                scCd = new int[1];
                scCd[0] = PublishingConstants.DB_INT_NULL;
            }

            int sitenLen = 0;
            int eigyoLen = 0;
            int scLen = 0;

            sitenLen = sitenCd.length;
            if (eigyoCd != null) {
                eigyoLen = eigyoCd.length;
            }
            if (scCd != null) {
                scLen = scCd.length;
            }

            HintClause hintClause = new HintClause();
            hintClause.setComment(HINT_INS);

            InsertClause insClause = new InsertClause();

            for (int i = 0; i < sitenLen; i++) {
                insClause.clear();

                insClause.stringColumn("A_USER_ID").setValue(reqMessage.getUserId());
                insClause.stringColumn("A_USER_NM").setValue(reqMessage.getUserNm());
                insClause.intColumn("A_USERKBN_CD").setValue(reqMessage.getUserKbnCd());
                insClause.stringColumn("A_TERM_ID").setValue(reqMessage.getTermId());
                insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
                insClause.stringColumn("A_REC_UPDATE_ID").setValue(reqMessage.getPersonalUserId());

                insClause.longColumn("A_USER_KAN_ID").setValue(
                        OracleSequenceGenerator.nextLongValue(conn, "A_USER_KAN_ID_SEQ"));

                insClause.intColumn("A_SITEN_CD").setValue(sitenCd[i]);

                if (eigyoLen > i) {
                    insClause.intColumn("A_EIGYO_CD").setValue(eigyoCd[i]);
                } else {
                    insClause.intColumn("A_EIGYO_CD").setValue(PublishingConstants.DB_INT_NULL);
                }

                if (scLen > i) {
                    insClause.intColumn("A_SC_CD").setValue(scCd[i]);
                } else {
                    insClause.intColumn("A_SC_CD").setValue(PublishingConstants.DB_INT_NULL);
                }

                SimpleSQLExecuter.insert(conn, "E_USER" + dblinkName, insClause, hintClause);
            }

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }
    }

    /**
     * <p>[概 要] 多発警報設定が可能である警報種別であるかどうかを判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
   　* <p>[履 歴] CWK2-0257PT2 対応により追加。</p>
     * @param keihouSbtCd 警報種別CD
     * @return 多発警報設定が可能である場合はtrue、そうでない場合はfalse
     */
    public static boolean isPossibleChattering(int keihouSbtCd) {

        return keihouSbtCd == KeihouSbtCdConstants.MJ
                || keihouSbtCd == KeihouSbtCdConstants.MN
                || keihouSbtCd == KeihouSbtCdConstants.ST
                || keihouSbtCd == KeihouSbtCdConstants.POWER_FAILURE;
    }

    /**
     * <p>[概 要] ＤＢシステム日付を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0169MA対応により追加。
     * @param conn コネクション
     * @return ＤＢシステム日付
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    public static final Timestamp getSysdate(DBConnection conn)
        throws BusinessComponentException, EscapeBusinessComponentException {
        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment("PublishingUtil"));
        SelectClause sel = new SelectClause();
        sel.column("SYSDATE");
        try {
            List result = (List)SimpleSQLExecuter.select(conn, "DUAL", sel, hint);
            if (result.size() > 0) {
                Map map = (Map)result.get(0);
                return (Timestamp)map.get("SYSDATE");
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        return null;
    }
}

/*
 * $Log: PublishingUtil.java,v $
 * Revision 1.5  2017/06/27 02:03:36  t.tagashira
 * DBLink名取得方法の変更
 *
 */