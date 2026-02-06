package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
//CW22-0343 SI追加行
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
//CW22-0343 SI追加行
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoSibtCd;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] M系異常変化対象となる警報情報を取得します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2007/2/01 v2_2-18 新規
 *            2007/4/04 CW22-0256 SIバグ修正
 *            2007/4/25 CW22-0340 SIバグ修正
 *            2007/4/25 CW22-0343 SIバグ修正</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/2/01 山田 直樹 初版
 * @author 2007/4/04 山田 直樹 CW22-0256 SIバグ修正
 * @author 2007/4/25 山田 直樹 CW22-0340 SIバグ修正
 * @author 2007/4/25 山田 直樹 CW22-0343 SIバグ修正
 */
final class SelectTimerCommunicateInfoGenDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectTimerCommunicateInfoGenDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";
    
    //CW22-0340 SI追加行
    /**
     * 使用スキーマ名です。
     */
    private static String useSchemaName = "";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視装置M系異常変化対象取得処理";

    //CW22-0343 SI変更開始
	///**
	// * ヒント句です。
	// */
	//private static final String HINT
	//= DBUtil.createSelHint("LEADING(E_BILTEIDEN_MNG) INDEX(E_BILTEIDEN_MNG E_BILTEIDEN_MNG_U1) "
	//        + "INDEX(E_SOTI E_SOTI_N13) "
	//        + "INDEX(E_KEIHO E_KEIHO_N2) "
	//        + "INDEX(E_TUSHIN_MNG E_TUSHIN_MNG_P) "
	//        + "INDEX(E_KEIHOR E_KEIHOR_P) "
	//        //CW22-0256 追加開始
	//        + " INDEX(E_XFER E_XFER_N7)"
	//        //CW22-0256 追加終了
	//        + "USE_NL(E_KEIHOR) "
	//        + "USE_NL(E_SOTI) "
	//        + "USE_NL(E_KEIHO) "
	//        + "USE_NL(E_TUSHIN_MNG) "
	//        , "SelectTimerCommunicateInfoGenDAO");
	//
	///**
	// * ヒント句です。
	// */
	//private static final String HINT2
	//= DBUtil.createSelHint("INDEX(E_SOTI E_SOTI_N13)"
	//        + "INDEX(E_XFER E_XFER_N2)"
	//        + "INDEX(E_KEIHO E_KEIHO_N2)"
	//        + "INDEX(E_CENTER_DIV E_CENTER_DIV_N1)"
	//        , "SelectTimerCommunicateInfoGenDAO");
    
    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createSelHint("", "SelectTimerCommunicateInfoGenDAO");
    //CW22-0343 SI変更終了

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectTimerCommunicateInfoGenDAO.class);

    /**
    * <p>[概 要] コンストラクタです。 </p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param newFunctionName 実行機能名
    * @param newUserId ユーザID
    * @param schemaName スキーマ名
    */
    //CW22-0340 SI変更行
    //public SelectTimerCommunicateInfoGenDAO(String newFunctionName, String newUserId) {
    public SelectTimerCommunicateInfoGenDAO(String newFunctionName, String newUserId, String schemaName) {
    	
        super(FUNCTION_NAME, newUserId);
        useSchemaName = schemaName;
        
    }

    //CW22-0340 SI削除開始
    ///**
    // * 検索用のSQL文です。
    // */
	//private static final String SELECT_SQL
	//
	//// 対象ビル内停電端子にて通信異常が起こっているかを取得します。
	//= "SELECT " + HINT
	//+       " E_BILTEIDEN_MNG.A_BILL_ID,"                          // ビルID
	//+       " E_BILTEIDEN_MNG.A_SOTI_ID"                           // 装置ID
	////CW22-0340 SI変更開始
	////+  " FROM E_BILTEIDEN_MNG,"                                    // ビル停電管理E
	////+       " E_KEIHOR,"                                           // 警報履歴E
	////+       " E_SOTI,"                                             // 監視装置E
	////+       " E_KEIHO,"                                            // 発生中警報E
	//////CW22-0256 追加開始
	////+       " E_XFER,"                                             // 情報転送装置E
	//////CW22-0256 追加終了
	////+       " E_TUSHIN_MNG"                                        // 通信異常管理E
	//+  " FROM " + useSchemaName + "E_BILTEIDEN_MNG,"                // ビル停電管理E
	//+          useSchemaName + "E_KEIHOR,"                         // 警報履歴E
	//+          useSchemaName + "E_SOTI,"                           // 監視装置E
	//+          useSchemaName + "E_KEIHO,"                          // 発生中警報E
	//+          useSchemaName + "E_XFER,"                           // 情報転送装置E
	//+          useSchemaName + "E_TUSHIN_MNG"                      // 通信異常管理E
	////CW22-0340 SI変更終了
	//+ " WHERE E_BILTEIDEN_MNG.A_SOTI_ID = ?"                       // パラメータ1: 監視装置ID
	//+   " AND E_SOTI.A_SOTI_ID = E_BILTEIDEN_MNG.A_SOTI_ID"        //装置ID=装置ID
	//+   " AND E_BILTEIDEN_MNG.A_SAI_TKEIHO_HAT_ID = E_KEIHOR.A_KEIHO_ID" //最新発生警報ID=警報ID
	//+   " AND E_KEIHOR.A_KEIHO_SIBT_CD IN ( "                      // 警報識別CD
	//+         KeihoSibtCd.GROUND.getValue() + ", "                 // 1:"地気変化通知"
	//+         KeihoSibtCd.TIME_THRHLD.getValue() + " ) "           // 3:"時間しきい値警報"
	//+   " AND E_SOTI.A_GENYOU_FLG    = " + GenyouFlgConstants.FLAG_ON
	//+   " AND ((E_KEIHO.A_SOTI_ID = E_SOTI.A_SOTI_ID"              // 監視装置ID=監視装置ID
	//+          " AND E_KEIHO.A_KEIHOUSBT_CD =" + KeihouSbtCdConstants.COMM_TROUBLE
	//+          " AND E_TUSHIN_MNG.A_KEIHO_ID = E_KEIHO.A_KEIHO_ID" // 監視装置ID=監視装置ID
	//+          " AND E_TUSHIN_MNG.A_HE_HU_FLG = " + HeHuFlgConstants.GENERATING + ")"
	////CW22-0256 追加開始
	//+   " OR   (E_XFER.A_XFER_ID = E_SOTI.A_XFER_ID"              // 転送装置ID=転送装置ID
	//+          " AND E_XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
	//+          " AND E_KEIHO.A_SOTI_ID = E_XFER.A_CENTER_DIV_ID"
	//+          " AND E_KEIHO.A_KEIHOUSBT_CD =" + KeihouSbtCdConstants.COMM_TROUBLE
	//+          " AND E_KEIHO.A_KEIHO_SIBT_CD = " + KeihoSibtCd.COMM_TRBL.getValue()
	//+          " AND E_TUSHIN_MNG.A_KEIHO_ID = E_KEIHO.A_KEIHO_ID" // 監視装置ID=監視装置ID
	//+          " AND E_TUSHIN_MNG.A_HE_HU_FLG = " + HeHuFlgConstants.GENERATING + ")"
	////CW22-0256 追加終了
	//+   " OR   (E_KEIHO.A_SOTI_ID = E_SOTI.A_XFER_ID"              // 転送装置ID=転送装置ID
	//+          " AND E_KEIHO.A_KEIHOUSBT_CD =" + KeihouSbtCdConstants.COMM_TROUBLE
	//+          " AND E_TUSHIN_MNG.A_KEIHO_ID = E_KEIHO.A_KEIHO_ID" // 監視装置ID=監視装置ID
	//+          " AND E_TUSHIN_MNG.A_HE_HU_FLG = " + HeHuFlgConstants.GENERATING + ")"
	//+   " OR   (E_KEIHO.A_SOTI_ID = E_SOTI.A_XFERUNIT_ID"          // ユニット装置ID=ユニット装置ID
	//+          " AND E_KEIHO.A_KEIHOUSBT_CD =" + KeihouSbtCdConstants.COMM_TROUBLE
	//+          " AND E_KEIHO.A_KEIHO_SIBT_CD = " + KeihoSibtCd.COMM_TRBL.getValue()
	//+          " AND E_KEIHO.A_KEIHO_SIST_CD IN ("                 // 警報識別詳細CD
	//+            KeihoSistCdConstants.SLU_COMM_ERROR + ", "        // 10:"S/L-U通信異常"
	//+            KeihoSistCdConstants.MLU_COMM_ERROR + ", "        // 11:"M/L-U通信異常"
	//+            KeihoSistCdConstants.FU_COMM_ERROR + ") "         // 12:"FU通信異常"
	//+          " AND E_TUSHIN_MNG.A_KEIHO_ID = E_KEIHO.A_KEIHO_ID" // 監視装置ID=監視装置ID
	//+          " AND E_TUSHIN_MNG.A_HE_HU_FLG = " + HeHuFlgConstants.GENERATING + "))"
	//
	//// 2) 基盤にかかわる警報は発生・復旧共に取得しません。
	//+   " AND NOT EXISTS"
	//+        " (SELECT " + HINT2
	//+                " E_KEIHO.A_SOTI_ID"                            // 装置ID
	////CW22-0340 SI変更開始
	////+           " FROM E_KEIHO,"                                     // 発生中警報E
	////+                " E_CENTER_DIV,"                                // センタ接続装置E
	////+                " E_XFER,"                                      // 情報転送装置E
	////+                " E_SOTI"                                       // 監視装置E
	//+           " FROM "+ useSchemaName + "E_KEIHO,"                   // 発生中警報E
	//+                useSchemaName + "E_CENTER_DIV,"                   // センタ接続装置E
	//+                useSchemaName + "E_XFER,"                         // 情報転送装置E
	//+                useSchemaName + "E_SOTI"                          // 監視装置E
	////CW22-0340 SI変更終了
	//+          " WHERE E_SOTI.A_SOTI_ID = E_BILTEIDEN_MNG.A_SOTI_ID" // パラメータ1: 監視装置ID
	//+            " AND E_XFER.A_XFER_ID = E_SOTI.A_XFER_ID"          // パラメータ1: 監視装置ID
	//+            " AND E_KEIHO.A_SOTI_ID = E_XFER.A_CENTER_DIV_ID"   //センタID=センタID
	//+            " AND E_KEIHO.A_KEIHO_SIST_CD IN ( "                // 警報識別CD
	//+                  KeihoSistCdConstants.BASE_ERROR + " ) "       // 7:"基盤異常"
	//+            " AND E_CENTER_DIV.A_CENTER_DIV_ID = E_XFER.A_CENTER_DIV_ID" //センタID=センタID
	//+            " AND E_CENTER_DIV.A_GENYOU_FLG    = " + GenyouFlgConstants.FLAG_ON
	//+            " AND E_SOTI.A_GENYOU_FLG    = " + GenyouFlgConstants.FLAG_ON
	//+            " AND E_XFER.A_GENYOU_FLG    = " + GenyouFlgConstants.FLAG_ON + ") ";
    //CW22-0340 SI削除終了


    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
    	
    	//CW22-0343 SI変更開始
		////CW22-0340 SI追加開始
		///**
		// * 検索用のSQL文です。
		// */
		//String SELECT_SQL
		//
		//// 対象ビル内停電端子にて通信異常が起こっているかを取得します。
		//= "SELECT " + HINT
		//+       " E_BILTEIDEN_MNG.A_BILL_ID,"                          // ビルID
		//+       " E_BILTEIDEN_MNG.A_SOTI_ID"                           // 装置ID
		////CW22-0340 SI変更開始
		////+  " FROM E_BILTEIDEN_MNG,"                                    // ビル停電管理E
		////+       " E_KEIHOR,"                                           // 警報履歴E
		////+       " E_SOTI,"                                             // 監視装置E
		////+       " E_KEIHO,"                                            // 発生中警報E
		//////CW22-0256 追加開始
		////+       " E_XFER,"                                             // 情報転送装置E
		//////CW22-0256 追加終了
		////+       " E_TUSHIN_MNG"                                        // 通信異常管理E
		//+  " FROM " + useSchemaName + "E_BILTEIDEN_MNG,"                // ビル停電管理E
		//+          useSchemaName + "E_KEIHOR,"                         // 警報履歴E
		//+          useSchemaName + "E_SOTI,"                           // 監視装置E
		//+          useSchemaName + "E_KEIHO,"                          // 発生中警報E
		//+          useSchemaName + "E_XFER,"                           // 情報転送装置E
		//+          useSchemaName + "E_TUSHIN_MNG"                      // 通信異常管理E
		////CW22-0340 SI変更終了
		//+ " WHERE E_BILTEIDEN_MNG.A_SOTI_ID = ?"                       // パラメータ1: 監視装置ID
		//+   " AND E_SOTI.A_SOTI_ID = E_BILTEIDEN_MNG.A_SOTI_ID"        //装置ID=装置ID
		//+   " AND E_BILTEIDEN_MNG.A_SAI_TKEIHO_HAT_ID = E_KEIHOR.A_KEIHO_ID" //最新発生警報ID=警報ID
		//+   " AND E_KEIHOR.A_KEIHO_SIBT_CD IN ( "                      // 警報識別CD
		//+         KeihoSibtCd.GROUND.getValue() + ", "                 // 1:"地気変化通知"
		//+         KeihoSibtCd.TIME_THRHLD.getValue() + " ) "           // 3:"時間しきい値警報"
		//+   " AND E_SOTI.A_GENYOU_FLG    = " + GenyouFlgConstants.FLAG_ON
		//+   " AND ((E_KEIHO.A_SOTI_ID = E_SOTI.A_SOTI_ID"              // 監視装置ID=監視装置ID
		//+          " AND E_KEIHO.A_KEIHOUSBT_CD =" + KeihouSbtCdConstants.COMM_TROUBLE
		//+          " AND E_TUSHIN_MNG.A_KEIHO_ID = E_KEIHO.A_KEIHO_ID" // 監視装置ID=監視装置ID
		//+          " AND E_TUSHIN_MNG.A_HE_HU_FLG = " + HeHuFlgConstants.GENERATING + ")"
		////CW22-0256 追加開始
		//+   " OR   (E_XFER.A_XFER_ID = E_SOTI.A_XFER_ID"              // 転送装置ID=転送装置ID
		//+          " AND E_XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
		//+          " AND E_KEIHO.A_SOTI_ID = E_XFER.A_CENTER_DIV_ID"
		//+          " AND E_KEIHO.A_KEIHOUSBT_CD =" + KeihouSbtCdConstants.COMM_TROUBLE
		//+          " AND E_KEIHO.A_KEIHO_SIBT_CD = " + KeihoSibtCd.COMM_TRBL.getValue()
		//+          " AND E_TUSHIN_MNG.A_KEIHO_ID = E_KEIHO.A_KEIHO_ID" // 監視装置ID=監視装置ID
		//+          " AND E_TUSHIN_MNG.A_HE_HU_FLG = " + HeHuFlgConstants.GENERATING + ")"
		////CW22-0256 追加終了
		//+   " OR   (E_KEIHO.A_SOTI_ID = E_SOTI.A_XFER_ID"              // 転送装置ID=転送装置ID
		//+          " AND E_KEIHO.A_KEIHOUSBT_CD =" + KeihouSbtCdConstants.COMM_TROUBLE
		//+          " AND E_TUSHIN_MNG.A_KEIHO_ID = E_KEIHO.A_KEIHO_ID" // 監視装置ID=監視装置ID
		//+          " AND E_TUSHIN_MNG.A_HE_HU_FLG = " + HeHuFlgConstants.GENERATING + ")"
		//+   " OR   (E_KEIHO.A_SOTI_ID = E_SOTI.A_XFERUNIT_ID"          // ユニット装置ID=ユニット装置ID
		//+          " AND E_KEIHO.A_KEIHOUSBT_CD =" + KeihouSbtCdConstants.COMM_TROUBLE
		//+          " AND E_KEIHO.A_KEIHO_SIBT_CD = " + KeihoSibtCd.COMM_TRBL.getValue()
		//+          " AND E_KEIHO.A_KEIHO_SIST_CD IN ("                 // 警報識別詳細CD
		//+            KeihoSistCdConstants.SLU_COMM_ERROR + ", "        // 10:"S/L-U通信異常"
		//+            KeihoSistCdConstants.MLU_COMM_ERROR + ", "        // 11:"M/L-U通信異常"
		//+            KeihoSistCdConstants.FU_COMM_ERROR + ") "         // 12:"FU通信異常"
		//+          " AND E_TUSHIN_MNG.A_KEIHO_ID = E_KEIHO.A_KEIHO_ID" // 監視装置ID=監視装置ID
		//+          " AND E_TUSHIN_MNG.A_HE_HU_FLG = " + HeHuFlgConstants.GENERATING + "))"
		//
		//// 2) 基盤にかかわる警報は発生・復旧共に取得しません。
		//+   " AND NOT EXISTS"
		//+        " (SELECT " + HINT2
		//+                " E_KEIHO.A_SOTI_ID"                            // 装置ID
		////CW22-0340 SI変更開始
		////+           " FROM E_KEIHO,"                                     // 発生中警報E
		////+                " E_CENTER_DIV,"                                // センタ接続装置E
		////+                " E_XFER,"                                      // 情報転送装置E
		////+                " E_SOTI"                                       // 監視装置E
		//+           " FROM "+ useSchemaName + "E_KEIHO,"                   // 発生中警報E
		//+                useSchemaName + "E_CENTER_DIV,"                   // センタ接続装置E
		//+                useSchemaName + "E_XFER,"                         // 情報転送装置E
		//+                useSchemaName + "E_SOTI"                          // 監視装置E
		////CW22-0340 SI変更終了
		//+          " WHERE E_SOTI.A_SOTI_ID = E_BILTEIDEN_MNG.A_SOTI_ID" // パラメータ1: 監視装置ID
		//+            " AND E_XFER.A_XFER_ID = E_SOTI.A_XFER_ID"          // パラメータ1: 監視装置ID
		//+            " AND E_KEIHO.A_SOTI_ID = E_XFER.A_CENTER_DIV_ID"   //センタID=センタID
		//+            " AND E_KEIHO.A_KEIHO_SIST_CD IN ( "                // 警報識別CD
		//+                  KeihoSistCdConstants.BASE_ERROR + " ) "       // 7:"基盤異常"
		//+            " AND E_CENTER_DIV.A_CENTER_DIV_ID = E_XFER.A_CENTER_DIV_ID" //センタID=センタID
		//+            " AND E_CENTER_DIV.A_GENYOU_FLG    = " + GenyouFlgConstants.FLAG_ON
		//+            " AND E_SOTI.A_GENYOU_FLG    = " + GenyouFlgConstants.FLAG_ON
		//+            " AND E_XFER.A_GENYOU_FLG    = " + GenyouFlgConstants.FLAG_ON + ") ";
		//
		////CW22-0340 SI追加終了
    	
        String SELECT_SQL
		
		= "SELECT " + HINT + " SUM(ALL_TRBL.CNT) AS CNT FROM ("

        // 1) 監視装置
        +   "SELECT COUNT(*) AS CNT FROM " + useSchemaName + "E_KEIHO"
        +   " INNER JOIN " + useSchemaName + "E_TUSHIN_MNG ON"
        +           " E_TUSHIN_MNG.A_KEIHO_ID = E_KEIHO.A_KEIHO_ID"
        +       " AND E_TUSHIN_MNG.A_HE_HU_FLG = " + HeHuFlgConstants.GENERATING    // 発生
        +   " WHERE"
        +           " E_KEIHO.A_SOTI_ID = ?"    // パラメータ1: 監視装置ID
        +       " AND E_KEIHO.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE    // 3:通信異常
        +       " AND E_KEIHO.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.CHANGE_GROUND  // 1:地気変化通知
        +       " AND E_KEIHO.A_KEIHO_SIST_CD IN ("
        +               KeihoSistCdConstants.SOTI_COMM_ERROR + ", "     //13:装置通信異常
        +               KeihoSistCdConstants.MLU_COMM_ERROR + ")"       //11:M/L-U通信異常(RE-U)

        + " UNION ALL"

        // 2) 監視装置⇒情報転送装置
        +   " SELECT COUNT(*) AS CNT FROM "+ useSchemaName + "E_SOTI"
        +   " INNER JOIN " + useSchemaName +"E_KEIHO ON"
        +           " E_KEIHO.A_SOTI_ID = E_SOTI.A_XFER_ID"
        +       " AND E_KEIHO.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE    // 3:通信異常
        +       " AND E_KEIHO.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE   // 5:通信異常
        +       " AND E_KEIHO.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.RE_COMM_ERROR  // 9:RE通信異常
        +   " INNER JOIN " + useSchemaName + "E_TUSHIN_MNG ON"
        +           " E_TUSHIN_MNG.A_KEIHO_ID = E_KEIHO.A_KEIHO_ID"
        +       " AND E_TUSHIN_MNG.A_HE_HU_FLG = " + HeHuFlgConstants.GENERATING    // 発生
        +   " WHERE"
        +           " E_SOTI.A_SOTI_ID = ?"     // パラメータ2: 監視装置ID
        +       " AND E_SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON

        + " UNION ALL"

        // 3) 監視装置⇒情報転送装置ユニット
        +   " SELECT COUNT(*) AS CNT FROM " + useSchemaName + "E_SOTI"
        +   " INNER JOIN " + useSchemaName + "E_KEIHO ON"
        +           " E_KEIHO.A_SOTI_ID = E_SOTI.A_XFERUNIT_ID"
        +       " AND E_KEIHO.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE    // 3:通信異常
        +       " AND E_KEIHO.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE   // 5:通信異常
        +       " AND E_KEIHO.A_KEIHO_SIST_CD IN ("
        +               KeihoSistCdConstants.SLU_COMM_ERROR + ", "     //10:S/L-U通信異常
        +               KeihoSistCdConstants.MLU_COMM_ERROR + ", "     //11:M/L-U通信異常
        +               KeihoSistCdConstants.FU_COMM_ERROR + ")"       //12:FU通信異常
        +   " INNER JOIN " + useSchemaName + "E_TUSHIN_MNG ON"
        +           " E_TUSHIN_MNG.A_KEIHO_ID = E_KEIHO.A_KEIHO_ID"
        +       " AND E_TUSHIN_MNG.A_HE_HU_FLG = " + HeHuFlgConstants.GENERATING    // 発生
        +   " WHERE"
        +           " E_SOTI.A_SOTI_ID = ?"     // パラメータ3: 監視装置ID
        +       " AND E_SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON

        + " UNION ALL"

        // 4) 監視装置⇒情報転送装置⇒センタ接続装置
        +   " SELECT COUNT(*) AS CNT FROM " + useSchemaName + "E_SOTI"
        +   " INNER JOIN " + useSchemaName + "E_XFER ON"
        +           " E_XFER.A_XFER_ID = E_SOTI.A_XFER_ID"
        +       " AND E_XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        +   " INNER JOIN " + useSchemaName + "E_KEIHO ON"
        +           " E_KEIHO.A_SOTI_ID = E_XFER.A_CENTER_DIV_ID"
        +       " AND E_KEIHO.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE    // 3:通信異常
        +       " AND E_KEIHO.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE   // 5:通信異常
        +       " AND E_KEIHO.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.MURE_COMM_ERROR    // 8:MURE/IMRE通信異常
        +   " WHERE"
        +           " E_SOTI.A_SOTI_ID = ?"     // パラメータ4: 監視装置ID
        +       " AND E_SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON

        + ") ALL_TRBL";

        //CW22-0343 SI変更終了
        
        return SELECT_SQL;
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

        ResultPowerfailDetailBO bo = (ResultPowerfailDetailBO)ibo;

        int index = 1;
        ps.setString(index++, bo.getKansiId());
        //CW22-0343 SI追加開始
        ps.setString(index++, bo.getKansiId());
        ps.setString(index++, bo.getKansiId());
        ps.setString(index++, bo.getKansiId());
        //CW22-0343 SI追加終了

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

    	//CW22-0343 SI変更開始
		//List list = new ArrayList();
		//
		//while (rs.next()) {
		//
		//    MsystemTroubleBO mTroubleBO = new MsystemTroubleBO();
		//
		//    mTroubleBO.setBillId(rs.getString("A_BILL_ID")); //  ビルID
		//    mTroubleBO.setSotiId(rs.getString("A_SOTI_ID")); //  監視装置ID
		//
		//    if (MHH.isDebug()) {
		//        MHH.debug("A_BILL_ID=" + rs.getString("A_BILL_ID"));
		//        MHH.debug("A_SOTI_ID=" + rs.getString("A_SOTI_ID"));
		//    }
		//
		//    list.add(mTroubleBO);
		//}
		//
		//return list;
    	
        ResultSetWrap rsWrap = new ResultSetWrap(rs);
        List ret = new ArrayList();

        if (rsWrap.next()) {
            ret.add(rsWrap.getIntegerClass("CNT"));
        }
        if (MHH.isDebug()) {
    		MHH.debug("Ｍ系異常件数 =" + rsWrap.getIntegerClass("CNT"));
        }

        return ret;
        //CW22-0343 SI変更終了
    }

}

/*
 * $Log: SelectTimerCommunicateInfoGenDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
