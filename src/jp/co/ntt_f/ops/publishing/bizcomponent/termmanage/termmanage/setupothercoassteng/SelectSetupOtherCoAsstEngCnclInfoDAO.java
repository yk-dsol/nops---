package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupothercoassteng;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupothercoassteng.SetupOtherCoAsstEngBO;
import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;

import jp.co.ntt_f.ops.common.constants.EngBatSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.MoktkiKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.KyoyuFlgConstants;
// CWIII-0657 行修正
//import jp.co.ntt_f.ops.publishing.common.services.db.AbstractDblinkSelectDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractDblinkSelectDAO;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;

/**
 * <p>[概 要] 監視解除エンジン情報取得DAOクラスです。</p>
 * <p>[詳 細] 監視解除エンジン情報の検索クラスです。
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/01/23 CWIII-0657 変更</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 平田 幸士
 * @author 2017/01/23 飯島 健一 CWIII-0657 変更
 */
public final class SelectSetupOtherCoAsstEngCnclInfoDAO extends AbstractDblinkSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SETUP_OTHER_CO_ASST_ENG_CNCL_INFO_DAO";

    /**
     * 監視解除状態フラグ(監視解除状態)です。
     */
    private static final int MONITOR_CANCL_STS_ON = 1;

    /**
     * ヒント句(SELECT)です。
     */
    private static final String HINT = DBUtil.createSelHint("", "SelectSetupOtherCoAsstEngCnclInfoDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectSetupOtherCoAsstEngCnclInfoDAO.class);

    /**
    * <p>[概 要] コンストラクタです。 </p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param userId ユーザＩＤ
    */
    public SelectSetupOtherCoAsstEngCnclInfoDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ibo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject ibo) {

        //BOを取得をセット
        SetupOtherCoAsstEngBO bo = (SetupOtherCoAsstEngBO)ibo;
        Iterator inCnclIt = bo.getInCnclList().iterator();
        String soti = "NULL";
        String bill = "NULL";

        //監視装置IDリスト
        while (inCnclIt.hasNext()) {
            List ls = (List)inCnclIt.next();
            bill += ", '" + (String)ls.get(0) + "'";
            soti += ", '" + (String)ls.get(1) + "'";
        }

        StringBuffer sb = new StringBuffer();
        if (PublishingUtil.isSvreOpretion()) {

            //激甚時は自センタのViewを検索
            sb.append("SELECT ");
            sb.append(HINT);

            sb.append(" RTRIM(A.A_SOTI_ID)    A_SOTI_ID, ");     //監視装置ID
            sb.append(" RTRIM(C.A_SITEN_CD)   A_SITEN_CD, ");    //ブロック支店CD
            sb.append(" NVL(RTRIM(C.A_SITEN_NM), '？？？？？') A_SITEN_NM, "); //ブロック支店名称
            sb.append(" RTRIM(D.A_EIGYO_CD)   A_EIGYO_CD, ");    //県域支店CD
            sb.append(" NVL(RTRIM(D.A_EIGYO_NM), '？？？？？') A_EIGYO_NM, "); //県域支店名称
            sb.append(" RTRIM(E.A_SC_CD)      A_SC_CD, ");       //サービスセンタCD
            sb.append(" NVL(RTRIM(E.A_SC_NM), '？？？？？？？？？？') A_SC_NM, "); //サービスセンタ名称
            sb.append(" RTRIM(F.A_BILL_ID)    A_BILL_ID, ");     //ビルID
            sb.append(" RTRIM(J.A_CODE_PROP_NM)  BILL_RANK, ");  //ビルランク記号( 汎用コード名称 ◎)
            sb.append(" NVL(RTRIM(F.A_BILL_NM), '？？？？？？？？？？？？') A_BILL_NM, "); //ビル名称
            sb.append(" CASE ");
            sb.append("     WHEN G.A_BILL_OYA_ID IS NULL THEN " + KyoyuFlgConstants.NONE + " ");
            sb.append("     ELSE " + KyoyuFlgConstants.EXIST + " ");
            sb.append(" END KYOYU_FLG, "); //共有フラグ
            sb.append(" RTRIM(H.A_FLOOR_CD)   A_FLOOR_CD, ");    //設置フロアCD
            sb.append(" NVL(RTRIM(H.A_FLOOR_NM), '？？？？？') A_FLOOR_NM, "); //設置フロア名称
            sb.append(" NVL(RTRIM(A.A_SOT_NM1), '？？？？？？？？？？？？？？？') A_SOT_NM1, "); //監視装置名称（共有）
            sb.append(" NVL(RTRIM(A.A_SOT_NM2), '-') A_SOT_NM2, "); //監視装置名称（個別）
            sb.append(" RTRIM(A.A_GOKI)       A_GOKI, ");        //号器
            sb.append(" NVL(RTRIM(I.A_SISNKAI_NM), '？？？？？？？？？？？？？？？？？？？？') A_SISNKAI_NM, "); //資産管理会社名称
            sb.append(" A.A_KIKI_CD ");    //機器品名CD
            sb.append("FROM ");

            sb.append(" (SELECT A_SOTI_ID, A_SITEN_CD, A_EIGYO_CD, A_SC_CD, ");
            sb.append("  A_BILL_ID, A_FLOOR_CD, A_SOT_NM1, A_SOT_NM2, A_GOKI, A_SISNKAI_CD, A_KIKI_CD ");
            sb.append("  FROM V_SOTI ");
            sb.append("  WHERE A_SOTI_ID IN(");
            sb.append(soti);
            sb.append(") ");
            sb.append("   AND A_SISNKAI_CD = ?");
            sb.append("   AND A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ) A, ");          //監視装置View
            sb.append(" (SELECT A_SOTI_ID ");
            sb.append("  FROM V_UNTEN_TM ");
            sb.append("  WHERE A_ENGBATSBT_CD = '" + EngBatSbtCdConstants.ENGINE + "' ) B, ");        //設備運転状態View
            sb.append(" (SELECT A_SITEN_CD, A_SITEN_NM ");
            sb.append("  FROM E_SITEN ");
            sb.append("  WHERE A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ") C, ");          //ブロック支店En
            sb.append(" (SELECT A_EIGYO_CD, A_EIGYO_NM ");
            sb.append("  FROM E_EIGYO ");
            sb.append("  WHERE A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ") D, ");          //県域支店En
            sb.append(" (SELECT A_SC_CD, A_SC_NM ");
            sb.append("  FROM E_SC ");
            sb.append("  WHERE A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ") E, ");          //サービスセンタEn
            sb.append(" (SELECT A_BILL_ID, A_BILL_NM, A_BLRANK_CD ");
            sb.append("  FROM V_KIKIBILL ");
            sb.append("  WHERE A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ") F, ");          //ビルView
            sb.append(" (SELECT DISTINCT A_BILL_OYA_ID ");
            sb.append("  FROM V_BILL_TREE ");
            sb.append("  WHERE A_MOKTKI_KBN = " + MoktkiKbnCdConstants.ENGINE + " ");
            sb.append("   AND A_BILL_OYA_ID IN(");
            sb.append(bill);
            sb.append(") ) G, ");          //ビル階層View
            sb.append(" E_STFOOR H, ");                          //設置フロアEn
            sb.append(" (SELECT A_SISNKAI_CD, A_SISNKAI_NM ");
            sb.append("  FROM E_SISNKAI ");
            sb.append("  WHERE A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ") I, ");          //資産管理会社En

            sb.append(" E_MULTIPURP_CODE J ");                   //汎用コードマスタEn

            sb.append("WHERE ");
            sb.append(" A.A_SOTI_ID = B.A_SOTI_ID ");
            sb.append(" AND A.A_SITEN_CD = C.A_SITEN_CD ");
            sb.append(" AND A.A_EIGYO_CD = D.A_EIGYO_CD ");
            sb.append(" AND A.A_SC_CD = E.A_SC_CD ");
            sb.append(" AND A.A_BILL_ID = F.A_BILL_ID ");
            sb.append(" AND A.A_BILL_ID = G.A_BILL_OYA_ID(+) ");
            sb.append(" AND A.A_FLOOR_CD = H.A_FLOOR_CD ");
            sb.append(" AND A.A_SISNKAI_CD = I.A_SISNKAI_CD ");
            sb.append(" AND J.A_MULTCODE_ID = '" + MultipurpCodeManager.BILL_RANK + "' "); //ビルランクのコードID
            sb.append(" AND F.A_BLRANK_CD = J.A_CODE_PROP(+) "); //汎用コード属性１

        } else {
            //通常時
            if (bo.getCheckOpcSbt() == bo.getOpcSbtCd()
                    || bo.getCheckOpcSbt() == OpsSbtCdConstants.EAST + OpsSbtCdConstants.WEST) { //両センタまたは自センタの時
                sb.append("SELECT ");
                sb.append(HINT + " ");
                sb.append(" RTRIM(A.A_SOTI_ID)    A_SOTI_ID, ");     //監視装置ID
                sb.append(" RTRIM(C.A_SITEN_CD)   A_SITEN_CD, ");    //ブロック支店CD
                sb.append(" NVL(RTRIM(C.A_SITEN_NM), '？？？？？') A_SITEN_NM, "); //ブロック支店名称
                sb.append(" RTRIM(D.A_EIGYO_CD)   A_EIGYO_CD, ");    //県域支店CD
                sb.append(" NVL(RTRIM(D.A_EIGYO_NM), '？？？？？') A_EIGYO_NM, "); //県域支店名称
                sb.append(" RTRIM(E.A_SC_CD)      A_SC_CD, ");       //サービスセンタCD
                sb.append(" NVL(RTRIM(E.A_SC_NM), '？？？？？？？？？？') A_SC_NM, "); //サービスセンタ名称
                sb.append(" RTRIM(F.A_BILL_ID)    A_BILL_ID, ");     //ビルID
                sb.append(" RTRIM(J.A_CODE_PROP_NM)  BILL_RANK, ");  //ビルランク記号
                sb.append(" NVL(RTRIM(F.A_BILL_NM), '？？？？？？？？？？？？') A_BILL_NM, "); //ビル名称
                sb.append(" CASE ");
                sb.append("     WHEN G.A_BILL_OYA_ID IS NULL THEN " + KyoyuFlgConstants.NONE + " ");
                sb.append("     ELSE " + KyoyuFlgConstants.EXIST + " ");
                sb.append(" END KYOYU_FLG, "); //共有フラグ
                sb.append(" RTRIM(H.A_FLOOR_CD)   A_FLOOR_CD, ");    //設置フロアCD
                sb.append(" NVL(RTRIM(H.A_FLOOR_NM), '？？？？？') A_FLOOR_NM, "); //設置フロア名称
                sb.append(" NVL(RTRIM(A.A_SOT_NM1), '？？？？？？？？？？？？？？？') A_SOT_NM1, "); //監視装置名称（共有）
                sb.append(" NVL(RTRIM(A.A_SOT_NM2), '-') A_SOT_NM2, "); //監視装置名称（個別）
                sb.append(" RTRIM(A.A_GOKI)       A_GOKI, ");        //号器
                sb.append(" NVL(RTRIM(I.A_SISNKAI_NM), '？？？？？？？？？？？？？？？？？？？？') A_SISNKAI_NM, "); //資産管理会社名称
                sb.append(" A.A_KIKI_CD ");    //機器品名CD
                sb.append("FROM ");
                sb.append(" (SELECT A_SOTI_ID, A_SITEN_CD, A_EIGYO_CD, A_SC_CD, ");
                sb.append("  A_BILL_ID, A_FLOOR_CD, A_SOT_NM1, A_SOT_NM2, A_GOKI, A_SISNKAI_CD, A_KIKI_CD ");
                sb.append("  FROM E_SOTI ");
                sb.append("  WHERE A_SOTI_ID IN(");
                sb.append(soti);
                sb.append(") ");
                sb.append("   AND A_SISNKAI_CD = ?");
                sb.append("   AND A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ) A, ");          //監視装置En
                sb.append(" (SELECT A_SOTI_ID ");
                sb.append("  FROM E_UNTEN_TM ");
                sb.append("  WHERE A_ENGBATSBT_CD = '" + EngBatSbtCdConstants.ENGINE + "' ) B, ");        //設備運転状態En
                sb.append(" (SELECT A_SITEN_CD, A_SITEN_NM ");
                sb.append("  FROM E_SITEN ");
                sb.append("  WHERE A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ") C, ");          //ブロック支店En
                sb.append(" (SELECT A_EIGYO_CD, A_EIGYO_NM ");
                sb.append("  FROM E_EIGYO ");
                sb.append("  WHERE A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ") D, ");          //県域支店En
                sb.append(" (SELECT A_SC_CD, A_SC_NM ");
                sb.append("  FROM E_SC ");
                sb.append("  WHERE A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ") E, ");          //サービスセンタEn
                sb.append(" (SELECT A_BILL_ID, A_BILL_NM, A_BLRANK_CD ");
                sb.append("  FROM E_KIKIBILL ");
                sb.append("  WHERE A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ") F, ");          //ビルEn
                sb.append(" (SELECT DISTINCT A_BILL_OYA_ID ");
                sb.append("  FROM E_BILL_TREE ");
                sb.append("  WHERE A_MOKTKI_KBN = " + MoktkiKbnCdConstants.ENGINE + " "); //目的区分
                sb.append("   AND A_BILL_OYA_ID IN(");
                sb.append(bill);
                sb.append(") ) G, ");          //ビル階層En
                sb.append(" E_STFOOR H, ");                          //設置フロアEn
                sb.append(" (SELECT A_SISNKAI_CD, A_SISNKAI_NM ");
                sb.append("  FROM E_SISNKAI ");
                sb.append("  WHERE A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ") I, ");          //資産管理会社En
                sb.append(" E_MULTIPURP_CODE J ");                   //汎用コードマスタEn
                sb.append("WHERE ");
                sb.append(" A.A_SOTI_ID = B.A_SOTI_ID ");
                sb.append(" AND A.A_SITEN_CD = C.A_SITEN_CD ");
                sb.append(" AND A.A_EIGYO_CD = D.A_EIGYO_CD ");
                sb.append(" AND A.A_SC_CD = E.A_SC_CD ");
                sb.append(" AND A.A_BILL_ID = F.A_BILL_ID ");
                sb.append(" AND A.A_BILL_ID = G.A_BILL_OYA_ID(+) ");
                sb.append(" AND A.A_FLOOR_CD = H.A_FLOOR_CD ");
                sb.append(" AND A.A_SISNKAI_CD = I.A_SISNKAI_CD ");
                sb.append(" AND J.A_MULTCODE_ID = " + "'" + MultipurpCodeManager.BILL_RANK + "'" + " ");
                sb.append(" AND F.A_BLRANK_CD = J.A_CODE_PROP(+) ");
            }
            if (bo.getCheckOpcSbt() == OpsSbtCdConstants.EAST + OpsSbtCdConstants.WEST) { //両センタの時
                sb.append("UNION ");
            }
            if (bo.getCheckOpcSbt()
                    == (bo.getOpcSbtCd() == OpsSbtCdConstants.EAST
                            ? OpsSbtCdConstants.WEST
                            : OpsSbtCdConstants.EAST)
                           || bo.getCheckOpcSbt() == OpsSbtCdConstants.EAST + OpsSbtCdConstants.WEST) { //対向センタまたは両センタの時
                sb.append("SELECT ");
                sb.append(" RTRIM(A.A_SOTI_ID)    A_SOTI_ID, ");     //監視装置ID
                sb.append(" RTRIM(C.A_SITEN_CD)   A_SITEN_CD, ");    //ブロック支店CD
                sb.append(" NVL(RTRIM(C.A_SITEN_NM), '？？？？？') A_SITEN_NM, "); //ブロック支店名称
                sb.append(" RTRIM(D.A_EIGYO_CD)   A_EIGYO_CD, ");    //県域支店CD
                sb.append(" NVL(RTRIM(D.A_EIGYO_NM), '？？？？？') A_EIGYO_NM, "); //県域支店名称
                sb.append(" RTRIM(E.A_SC_CD)      A_SC_CD, ");       //サービスセンタCD
                sb.append(" NVL(RTRIM(E.A_SC_NM), '？？？？？？？？？？') A_SC_NM, "); //サービスセンタ名称
                sb.append(" RTRIM(F.A_BILL_ID)    A_BILL_ID, ");     //ビルID
                sb.append(" RTRIM(J.A_CODE_PROP_NM)  BILL_RANK, ");  //ビルランク記号
                sb.append(" NVL(RTRIM(F.A_BILL_NM), '？？？？？？？？？？？？') A_BILL_NM, "); //ビル名称
                sb.append(" CASE ");
                sb.append("     WHEN G.A_BILL_OYA_ID IS NULL THEN " + KyoyuFlgConstants.NONE + " ");
                sb.append("     ELSE " + KyoyuFlgConstants.EXIST + " ");
                sb.append(" END KYOYU_FLG, "); //共有フラグ
                sb.append(" RTRIM(H.A_FLOOR_CD)   A_FLOOR_CD, ");    //設置フロアCD
                sb.append(" NVL(RTRIM(H.A_FLOOR_NM), '？？？？？') A_FLOOR_NM, "); //設置フロア名称
                sb.append(" NVL(RTRIM(A.A_SOT_NM1), '？？？？？？？？？？？？？？？') A_SOT_NM1, "); //監視装置名称（共有）
                sb.append(" NVL(RTRIM(A.A_SOT_NM2), '-') A_SOT_NM2, "); //監視装置名称（個別）
                sb.append(" RTRIM(A.A_GOKI)       A_GOKI, ");        //号器
                sb.append(" NVL(RTRIM(I.A_SISNKAI_NM), '？？？？？？？？？？？？？？？？？？？？') A_SISNKAI_NM, "); //資産管理会社名称
                sb.append(" A_KIKI_CD ");    //機器品名CD
                sb.append("FROM ");
                sb.append(" (SELECT A_SOTI_ID, A_SITEN_CD, A_EIGYO_CD, A_SC_CD, ");
                sb.append("  A_BILL_ID, A_FLOOR_CD, A_SOT_NM1, A_SOT_NM2, A_GOKI, A_SISNKAI_CD, A_KIKI_CD ");
                sb.append("  FROM E_SOTI" + getDblinkName() + " ");
                sb.append("  WHERE A_SOTI_ID IN(");
                sb.append(soti);
                sb.append(") ");
                sb.append("   AND A_SISNKAI_CD = ?");
                sb.append("   AND A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ) A, ");          //監視装置En
                sb.append(" (SELECT A_SOTI_ID ");
                sb.append("  FROM E_UNTEN_TM" + getDblinkName() + " ");
                sb.append("  WHERE A_ENGBATSBT_CD = '" + EngBatSbtCdConstants.ENGINE + "' ) B, ");        //設備運転状態En
                sb.append(" (SELECT A_SITEN_CD, A_SITEN_NM ");
                sb.append("  FROM E_SITEN ");
                sb.append("  WHERE A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ") C, ");          //ブロック支店En
                sb.append(" (SELECT A_EIGYO_CD, A_EIGYO_NM ");
                sb.append("  FROM E_EIGYO ");
                sb.append("  WHERE A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ") D, ");          //県域支店En
                sb.append(" (SELECT A_SC_CD, A_SC_NM ");
                sb.append("  FROM E_SC ");
                sb.append("  WHERE A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ") E, ");          //サービスセンタEn
                sb.append(" (SELECT A_BILL_ID, A_BILL_NM, A_BLRANK_CD ");
                sb.append("  FROM E_KIKIBILL" + getDblinkName() + " ");
                sb.append("  WHERE A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ") F, ");          //ビルEn
                sb.append(" (SELECT DISTINCT A_BILL_OYA_ID ");
                sb.append("  FROM E_BILL_TREE" + getDblinkName() + " ");
                sb.append("  WHERE A_MOKTKI_KBN = " + MoktkiKbnCdConstants.ENGINE + " "); //目的区分
                sb.append("   AND A_BILL_OYA_ID IN(");
                sb.append(bill);
                sb.append(") ) G, ");          //ビル階層En
                sb.append(" E_STFOOR H, ");                          //設置フロアEn
                sb.append(" (SELECT A_SISNKAI_CD, A_SISNKAI_NM ");
                sb.append("  FROM E_SISNKAI ");
                sb.append("  WHERE A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ") I, ");          //資産管理会社En
                sb.append(" E_MULTIPURP_CODE J ");                   //汎用コードマスタEn
                sb.append("WHERE ");
                sb.append(" A.A_SOTI_ID = B.A_SOTI_ID ");
                sb.append(" AND A.A_SITEN_CD = C.A_SITEN_CD ");
                sb.append(" AND A.A_EIGYO_CD = D.A_EIGYO_CD ");
                sb.append(" AND A.A_SC_CD = E.A_SC_CD ");
                sb.append(" AND A.A_BILL_ID = F.A_BILL_ID ");
                sb.append(" AND A.A_BILL_ID = G.A_BILL_OYA_ID(+) ");
                sb.append(" AND A.A_FLOOR_CD = H.A_FLOOR_CD ");
                sb.append(" AND A.A_SISNKAI_CD = I.A_SISNKAI_CD ");
                sb.append(" AND J.A_MULTCODE_ID = " + "'" + MultipurpCodeManager.BILL_RANK + "'" + " ");
                sb.append(" AND F.A_BLRANK_CD = J.A_CODE_PROP(+) ");
            }
        }
        sb.append("ORDER BY ");
        sb.append(" A_SITEN_CD ASC, ");   //ブロック支店CD    昇順
        sb.append(" A_EIGYO_CD ASC, ");   //県域支店CD        昇順
        sb.append(" A_SC_CD ASC, ");      //サービスセンタCD  昇順
        sb.append(" A_BILL_ID ASC, ");    //ビルID            昇順
        sb.append(" A_FLOOR_CD ASC, ");   //設置フロアCD      昇順
        sb.append(" A_KIKI_CD ASC, ");    //機器品名CD        昇順
        sb.append(" A_GOKI ASC ");        //号器              昇順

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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject ibo) throws SQLException {

        //BOを取得
        SetupOtherCoAsstEngBO bo = (SetupOtherCoAsstEngBO)ibo;

        //パラメータをセット
        int index = 0;

        if (PublishingUtil.isSvreOpretion()) {

            //激甚時
            ps.setInt(++index, bo.getSisnkaiCd());

        } else {

            //通常時
            if (bo.getCheckOpcSbt() == bo.getOpcSbtCd()
                    || bo.getCheckOpcSbt() == OpsSbtCdConstants.EAST + OpsSbtCdConstants.WEST) { //両センタまたは自センタの時
                ps.setInt(++index, bo.getSisnkaiCd());
            }
            if (bo.getCheckOpcSbt()
                    == (bo.getOpcSbtCd() == OpsSbtCdConstants.EAST
                            ? OpsSbtCdConstants.WEST
                            : OpsSbtCdConstants.EAST)
                           || bo.getCheckOpcSbt() == OpsSbtCdConstants.EAST + OpsSbtCdConstants.WEST) { //対向センタまたは両センタの時
                ps.setInt(++index, bo.getSisnkaiCd());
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

        while (rs.next()) {
            SetupOtherCoAsstEngBO row = new SetupOtherCoAsstEngBO();
            row.setSotiId(rs.getString("A_SOTI_ID"));
            row.setSitenCd(rs.getInt("A_SITEN_CD"));
            row.setSitenNm(rs.getString("A_SITEN_NM"));
            row.setPrefCd(rs.getInt("A_EIGYO_CD"));
            row.setPrefName(rs.getString("A_EIGYO_NM"));
            row.setScCd(rs.getInt("A_SC_CD"));
            row.setScNm(rs.getString("A_SC_NM"));
            row.setBillId(rs.getString("A_BILL_ID"));
            row.setBillRank(rs.getString("BILL_RANK"));
            row.setBillNm(rs.getString("A_BILL_NM"));
            row.setKyoyuFlg(rs.getInt("KYOYU_FLG"));
            row.setFloorCd(rs.getInt("A_FLOOR_CD"));
            row.setFloorNm(rs.getString("A_FLOOR_NM"));
            row.setSotiNameOwnership(rs.getString("A_SOT_NM1"));
            row.setSotiNameIndividual(rs.getString("A_SOT_NM2"));
            row.setGoki(rs.getInt("A_GOKI"));
            row.setSisnkaiNm(rs.getString("A_SISNKAI_NM"));
            row.setMonitorCanclSts(MONITOR_CANCL_STS_ON);
            row.setKikiCd(rs.getLong("A_KIKI_CD"));
            list.add(row);
        }
        return list;
    }

}

/*
 * $Log$
 */