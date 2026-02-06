package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ComAlarmCommTrblInfoGetRsltBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IComAlarmBilStatGetBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] お客様端末共有警報（通信異常）情報取得永続化データアクセスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <p>[履 歴] 2006/1/5 CWK2-0219PT 対応。
 *            2006/4/21 CWK2-0146 SI4 対応
 *            2012/7/20 故障管理ID:0001477 対応</p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/4/21 野崎 啓史 CWK2-0146 SI4 バグ修正
 * @author 2012/7/20 京谷 和浩 故障管理ID:0001477 対応
 */
public class CustTermComAlarmCommTrblInfoGetDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CustTermComAlarmCommTrblInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "お客様端末共有警報（通信異常）情報取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "CustTermComAlarmCommTrblInfoGetDAO");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(CustTermComAlarmCommTrblInfoGetDAO.class);

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ログに出力するユーザIDです。
     */
    private String userId;

    /**
     * SQLです。
     */
    private static final String[] SQL = {

        // 【パターン 1】自ビルに発生中の通信異常警報で、お客様端末の監視対象設備に影響を与えるもの
        // (a)センタ接続装置に発生中の通信異常警報
        "SELECT "
        + HINT
        +   " K.A_SOTI_ID SOTI_ID"
        +   ", K.A_KEIHO_SIBT_CD KEIHO_SIBT_CD"
        +   ", K.A_KEIHO_SIST_CD KEIHO_SIST_CD"
        +   ", MC.A_CODE_PROP2 CLASS_TYPE"
        +   ", TM.A_HE_HU_FLG HE_HU_FLG"
        + " FROM"
        +   " E_KEIHO K"
        +   ", E_KANSI_KEIHOSBT KKS"
        +   ", E_TUSHIN_MNG TM"
        +   ", E_MULTIPURP_CODE MC"
        + " WHERE"
        +   " K.A_BILL_ID = ?"
        +   " AND K.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE
        +   " AND K.A_MB_FLG = " + MbFlgConstants.M
        +   " AND KKS.A_TERM_ID = ?"
        +   " AND KKS.A_USERKBN_CD = " + UserDivCdConstants.CUSTOMER_USER
        +   " AND KKS.A_KEIHOUSBT_CD = K.A_KEIHOUSBT_CD"
        +   " AND"
        +   " ("
        +     "(EXISTS"
        +     "(SELECT 1"
        +     " FROM"
        +       " E_CENTER_DIV C"
        +       ", E_OK_KAN_SET_SISN CK"
        +     " WHERE"
        +       " C.A_CENTER_DIV_ID = K.A_SOTI_ID"
        +       " AND C.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        +       " AND CK.A_TERM_ID = ?"
        +       " AND CK.A_SISNKAI_CD = C.A_SISNKAI_CD"
        +     "))"
        +     " OR"
        +     " (EXISTS"
        +     "(SELECT 1"
        +     " FROM"
        +       " E_CENTER_DIV C"
        +       ", E_XFER X"
        +       ", E_OK_KAN_SET_SISN CK"
        +     " WHERE"
        +       " C.A_CENTER_DIV_ID = K.A_SOTI_ID"
        +       " AND C.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        +       " AND X.A_CENTER_DIV_ID = C.A_CENTER_DIV_ID"
        +       " AND X.A_BILL_ID = ?"
        +       " AND X.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        +       " AND CK.A_TERM_ID = ?"
        +       " AND CK.A_SISNKAI_CD = X.A_SISNKAI_CD"
        +     "))"
        +     " OR"
        +     " (EXISTS"
        +     "(SELECT 1"
        +     " FROM"
        +       " E_CENTER_DIV C"
        +       ", E_XFER X"
        +     " WHERE"
        +       " C.A_CENTER_DIV_ID = K.A_SOTI_ID"
        +       " AND C.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        +       " AND X.A_CENTER_DIV_ID = C.A_CENTER_DIV_ID"
        +       " AND X.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        +       " AND"
        +       " ("
        +         "(EXISTS"
        +         "(SELECT 1"
        +         " FROM"
        +           " E_XFERUNIT XU"
        +           ", E_OK_KAN_SET_SISN CK"
        +         " WHERE"
        +           " XU.A_XFER_ID = X.A_XFER_ID"
        +           " AND XU.A_BILL_ID = ?"
        +           " AND XU.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        +           " AND CK.A_TERM_ID = ?"
        +           " AND CK.A_SISNKAI_CD = XU.A_SISNKAI_CD"
        +         "))"
        +         " OR"
        +         " (EXISTS"
        +         "(SELECT 1"
        +         " FROM"
        +           " E_SOTI S"
        +           ", E_OK_KAN_SET_SISN CK"
        +         " WHERE"
        +           " S.A_XFER_ID = X.A_XFER_ID"
        +           " AND S.A_BILL_ID = ?"
        +           " AND S.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        +           " AND CK.A_TERM_ID = ?"
        +           " AND CK.A_SISNKAI_CD = S.A_SISNKAI_CD"
        +         "))"
        +       ")"
        +     "))"
        +   ")"
        +   " AND TM.A_KEIHO_ID(+) = K.A_KEIHO_ID"
        +   " AND TM.A_HE_HU_FLG(+) = " + HeHuFlgConstants.GENERATING
        +   " AND MC.A_MULTCODE_ID(+) = " + MultipurpCodeManager.ALARM_SBT_DETAIL
        +   " AND MC.A_CODE_PROP(+) = K.A_KEIHO_SIST_CD"
        +   " AND MC.A_YUKO_FROM_DT(+) <= SYSDATE"
        +   " AND MC.A_YUKO_END_DT(+) > SYSDATE"
        + " ORDER BY SOTI_ID",

        // (b)情報転送装置に発生中の通信異常警報
        "SELECT "
        + HINT
        +   " K.A_SOTI_ID SOTI_ID"
        +   ", K.A_KEIHO_SIBT_CD KEIHO_SIBT_CD"
        +   ", K.A_KEIHO_SIST_CD KEIHO_SIST_CD"
        +   ", MC.A_CODE_PROP2 CLASS_TYPE"
        +   ", TM.A_HE_HU_FLG HE_HU_FLG"
        + " FROM"
        +   " E_KEIHO K"
        +   ", E_KANSI_KEIHOSBT KKS"
        +   ", E_TUSHIN_MNG TM"
        +   ", E_MULTIPURP_CODE MC"
        + " WHERE"
        +   " K.A_BILL_ID = ?"
        +   " AND K.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE
        +   " AND K.A_MB_FLG = " + MbFlgConstants.M
        +   " AND KKS.A_TERM_ID = ?"
        +   " AND KKS.A_USERKBN_CD = " + UserDivCdConstants.CUSTOMER_USER
        +   " AND KKS.A_KEIHOUSBT_CD = K.A_KEIHOUSBT_CD"
        +   " AND"
        +   " ("
        +     "(EXISTS"
        +     "(SELECT 1"
        +     " FROM"
        +       " E_XFER X"
        +       ", E_OK_KAN_SET_SISN CK"
        +     " WHERE"
        +       " X.A_XFER_ID = K.A_SOTI_ID"
        +       " AND X.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        +       " AND CK.A_TERM_ID = ?"
        +       " AND CK.A_SISNKAI_CD = X.A_SISNKAI_CD"
        +     "))"
        +     " OR"
        +     " (EXISTS"
        +     "(SELECT 1"
        +     " FROM"
        +       " E_XFER X"
        +     " WHERE"
        +       " X.A_XFER_ID = K.A_SOTI_ID"
        +       " AND X.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        +       " AND"
        +       " ("
        +         "(EXISTS"
        +         "(SELECT 1"
        +         " FROM"
        +           " E_XFERUNIT XU"
        +           ", E_OK_KAN_SET_SISN CK"
        +         " WHERE"
        +           " XU.A_XFER_ID = X.A_XFER_ID"
        +           " AND XU.A_BILL_ID = ?"
        +           " AND XU.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        +           " AND CK.A_TERM_ID = ?"
        +           " AND CK.A_SISNKAI_CD = XU.A_SISNKAI_CD"
        +         "))"
        +         " OR"
        +         " (EXISTS"
        +         "(SELECT 1"
        +         " FROM"
        +           " E_SOTI S"
        +           ", E_OK_KAN_SET_SISN CK"
        +         " WHERE"
        +           " S.A_XFER_ID = X.A_XFER_ID"
        +           " AND S.A_BILL_ID = ?"
        +           " AND S.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        +           " AND CK.A_TERM_ID = ?"
        +           " AND CK.A_SISNKAI_CD = S.A_SISNKAI_CD"
        +         "))"
        +       ")"
        +     "))"
        +   ")"
        +   " AND TM.A_KEIHO_ID(+) = K.A_KEIHO_ID"
        +   " AND TM.A_HE_HU_FLG(+) = " + HeHuFlgConstants.GENERATING
        +   " AND MC.A_MULTCODE_ID(+) = " + MultipurpCodeManager.ALARM_SBT_DETAIL
        +   " AND MC.A_CODE_PROP(+) = K.A_KEIHO_SIST_CD"
        +   " AND MC.A_YUKO_FROM_DT(+) <= SYSDATE"
        +   " AND MC.A_YUKO_END_DT(+) > SYSDATE"
        + " ORDER BY SOTI_ID",

        // (c)情報転送装置ユニットに発生中の通信異常警報
        "SELECT "
        + HINT
        +   " K.A_SOTI_ID SOTI_ID"
        +   ", K.A_KEIHO_SIBT_CD KEIHO_SIBT_CD"
        +   ", K.A_KEIHO_SIST_CD KEIHO_SIST_CD"
        +   ", MC.A_CODE_PROP2 CLASS_TYPE"
        +   ", TM.A_HE_HU_FLG HE_HU_FLG"
        + " FROM"
        +   " E_KEIHO K"
        +   ", E_KANSI_KEIHOSBT KKS"
        +   ", E_TUSHIN_MNG TM"
        +   ", E_MULTIPURP_CODE MC"
        + " WHERE"
        +   " K.A_BILL_ID = ?"
        +   " AND K.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE
        +   " AND K.A_MB_FLG = " + MbFlgConstants.M
        +   " AND KKS.A_TERM_ID = ?"
        +   " AND KKS.A_USERKBN_CD = " + UserDivCdConstants.CUSTOMER_USER
        +   " AND KKS.A_KEIHOUSBT_CD = K.A_KEIHOUSBT_CD"
        +   " AND"
        +   " ("
        +     "(EXISTS"
        +     "(SELECT 1"
        +     " FROM"
        +       " E_XFERUNIT XU"
        +       ", E_OK_KAN_SET_SISN CK"
        +     " WHERE"
        +       " XU.A_XFERUNIT_ID = K.A_SOTI_ID"
        +       " AND XU.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        +       " AND CK.A_TERM_ID = ?"
        +       " AND CK.A_SISNKAI_CD = XU.A_SISNKAI_CD"
        +     "))"
        +     " OR"
        +     " (EXISTS"
        +     "(SELECT 1"
        +     " FROM"
        +       " E_XFERUNIT XU"
        +       ", E_SOTI S"
        +       ", E_OK_KAN_SET_SISN CK"
        +     " WHERE"
        +       " XU.A_XFERUNIT_ID = K.A_SOTI_ID"
        +       " AND XU.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        +       " AND S.A_XFERUNIT_ID = XU.A_XFERUNIT_ID"
        +       " AND S.A_BILL_ID = ?"
        +       " AND S.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        +       " AND CK.A_TERM_ID = ?"
        +       " AND CK.A_SISNKAI_CD = S.A_SISNKAI_CD"
        +     "))"
        +   ")"
        +   " AND TM.A_KEIHO_ID(+) = K.A_KEIHO_ID"
        +   " AND TM.A_HE_HU_FLG(+) = " + HeHuFlgConstants.GENERATING
        +   " AND MC.A_MULTCODE_ID(+) = " + MultipurpCodeManager.ALARM_SBT_DETAIL
        +   " AND MC.A_CODE_PROP(+) = K.A_KEIHO_SIST_CD"
        +   " AND MC.A_YUKO_FROM_DT(+) <= SYSDATE"
        +   " AND MC.A_YUKO_END_DT(+) > SYSDATE"
        + " ORDER BY SOTI_ID",

        // (d)監視装置に発生中の通信異常警報
        "SELECT "
        + HINT
        +   " K.A_SOTI_ID SOTI_ID"
        +   ", K.A_KEIHO_SIBT_CD KEIHO_SIBT_CD"
        +   ", K.A_KEIHO_SIST_CD KEIHO_SIST_CD"
        +   ", MC.A_CODE_PROP2 CLASS_TYPE"
        +   ", TM.A_HE_HU_FLG HE_HU_FLG"
        + " FROM"
        +   " E_KEIHO K"
        +   ", E_KANSI_KEIHOSBT KKS"
        +   ", E_SOTI S"
        +   ", E_TUSHIN_MNG TM"
        +   ", E_MULTIPURP_CODE MC"
        // CWK2-0146 SI4 追加開始
        +   ", E_OK_KAN_SET_SISN OS"
        // CWK2-0146 SI4 追加終了
        + " WHERE"
        +   " K.A_BILL_ID = ?"
        +   " AND K.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE
        +   " AND K.A_MB_FLG = " + MbFlgConstants.M
        +   " AND KKS.A_TERM_ID = ?"
        +   " AND KKS.A_USERKBN_CD = " + UserDivCdConstants.CUSTOMER_USER
        +   " AND KKS.A_KEIHOUSBT_CD = K.A_KEIHOUSBT_CD"
        +   " AND S.A_SOTI_ID = K.A_SOTI_ID"
        +   " AND S.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        // CWK2-0146 SI4 追加開始
        +   " AND OS.A_TERM_ID = ?"
        +   " AND OS.A_SISNKAI_CD = S.A_SISNKAI_CD"
        // CWK2-0146 SI4 追加終了
        +   " AND TM.A_KEIHO_ID(+) = K.A_KEIHO_ID"
        +   " AND TM.A_HE_HU_FLG(+) = " + HeHuFlgConstants.GENERATING
        +   " AND MC.A_MULTCODE_ID(+) = " + MultipurpCodeManager.ALARM_SBT_DETAIL
        +   " AND MC.A_CODE_PROP(+) = K.A_KEIHO_SIST_CD"
        +   " AND MC.A_YUKO_FROM_DT(+) <= SYSDATE"
        +   " AND MC.A_YUKO_END_DT(+) > SYSDATE"
        + " ORDER BY SOTI_ID",

        // 【パターン 2】自ビル(子)が影響を受ける親ビルに発生中の通信異常警報で、お客様端末の監視対象設備に影響を与えるもの
        // (a)センタ接続装置に発生中の通信異常警報
        "SELECT "
        + HINT
        +   " KK.A_SOTI_ID SOTI_ID"
        +   ", K.A_KEIHO_SIBT_CD KEIHO_SIBT_CD"
        +   ", K.A_KEIHO_SIST_CD KEIHO_SIST_CD"
        +   ", MC.A_CODE_PROP2 CLASS_TYPE"
        +   ", TM.A_HE_HU_FLG HE_HU_FLG"
        + " FROM"
        +   " E_KEIHO_KANREN KK"
        +   ", E_KANSI_KEIHOSBT KKS"
        +   ", E_KEIHO K"
        +   ", E_TUSHIN_MNG TM"
        +   ", E_MULTIPURP_CODE MC"
        + " WHERE"
        +   " KK.A_BILL_ID = ?"
        +   " AND KK.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE
        +   " AND KK.A_MB_FLG = " + MbFlgConstants.M
        +   " AND KKS.A_TERM_ID = ?"
        +   " AND KKS.A_USERKBN_CD = " + UserDivCdConstants.CUSTOMER_USER
        +   " AND KKS.A_KEIHOUSBT_CD = KK.A_KEIHOUSBT_CD"
        +   " AND"
        +   " ("
        +     "(EXISTS"
        +     "(SELECT 1"
        +     " FROM"
        +       " E_CENTER_DIV C"
        +       ", E_XFER X"
        +       ", E_OK_KAN_SET_SISN CK"
        +     " WHERE"
        +       " C.A_CENTER_DIV_ID = KK.A_SOTI_ID"
        +       " AND C.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        +       " AND X.A_CENTER_DIV_ID = C.A_CENTER_DIV_ID"
        +       " AND X.A_BILL_ID = ?"
        +       " AND X.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        +       " AND CK.A_TERM_ID = ?"
        +       " AND CK.A_SISNKAI_CD = X.A_SISNKAI_CD"
        +     "))"
        +     " OR"
        +     " (EXISTS"
        +     "(SELECT 1"
        +     " FROM"
        +       " E_CENTER_DIV C"
        +       ", E_XFER X"
        +     " WHERE"
        +       " C.A_CENTER_DIV_ID = KK.A_SOTI_ID"
        +       " AND C.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        +       " AND X.A_CENTER_DIV_ID = C.A_CENTER_DIV_ID"
        +       " AND X.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        +       " AND"
        +       " ("
        +         "(EXISTS"
        +         "(SELECT 1"
        +         " FROM"
        +           " E_XFERUNIT XU"
        +           ", E_OK_KAN_SET_SISN CK"
        +         " WHERE"
        +           " XU.A_XFER_ID = X.A_XFER_ID"
        +           " AND XU.A_BILL_ID = ?"
        +           " AND XU.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        +           " AND CK.A_TERM_ID = ?"
        +           " AND CK.A_SISNKAI_CD = XU.A_SISNKAI_CD"
        +         "))"
        +         " OR"
        +         " (EXISTS"
        +         "(SELECT 1"
        +         " FROM"
        +           " E_SOTI S"
        +           ", E_OK_KAN_SET_SISN CK"
        +         " WHERE"
        +           " S.A_XFER_ID = X.A_XFER_ID"
        +           " AND S.A_BILL_ID = ?"
        +           " AND S.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        +           " AND CK.A_TERM_ID = ?"
        +           " AND CK.A_SISNKAI_CD = S.A_SISNKAI_CD"
        +         "))"
        +       ")"
        +     "))"
        +   ")"
        +   " AND K.A_KEIHO_ID = KK.A_KEIHO_ID"
        +   " AND TM.A_KEIHO_ID(+) = KK.A_KEIHO_ID"
        +   " AND TM.A_HE_HU_FLG(+) = " + HeHuFlgConstants.GENERATING
        +   " AND MC.A_MULTCODE_ID(+) = " + MultipurpCodeManager.ALARM_SBT_DETAIL
        +   " AND MC.A_CODE_PROP(+) = K.A_KEIHO_SIST_CD"
        +   " AND MC.A_YUKO_FROM_DT(+) <= SYSDATE"
        +   " AND MC.A_YUKO_END_DT(+) > SYSDATE"
        + " ORDER BY SOTI_ID",

        // (b)情報転送装置に発生中の通信異常警報
        "SELECT "
        + HINT
        +   " KK.A_SOTI_ID SOTI_ID"
        +   ", K.A_KEIHO_SIBT_CD KEIHO_SIBT_CD"
        +   ", K.A_KEIHO_SIST_CD KEIHO_SIST_CD"
        +   ", MC.A_CODE_PROP2 CLASS_TYPE"
        +   ", TM.A_HE_HU_FLG HE_HU_FLG"
        + " FROM"
        +   " E_KEIHO_KANREN KK"
        +   ", E_KANSI_KEIHOSBT KKS"
        +   ", E_XFER X"
        +   ", E_KEIHO K"
        +   ", E_TUSHIN_MNG TM"
        +   ", E_MULTIPURP_CODE MC"
        + " WHERE"
        +   " KK.A_BILL_ID = ?"
        +   " AND KK.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE
        +   " AND KK.A_MB_FLG = " + MbFlgConstants.M
        +   " AND KKS.A_TERM_ID = ?"
        +   " AND KKS.A_USERKBN_CD = " + UserDivCdConstants.CUSTOMER_USER
        +   " AND KKS.A_KEIHOUSBT_CD = KK.A_KEIHOUSBT_CD"
        +   " AND X.A_XFER_ID = KK.A_SOTI_ID"
        +   " AND X.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        +   " AND"
        +   " ("
        +     "(EXISTS"
        +     "(SELECT 1"
        +     " FROM"
        +       " E_XFERUNIT XU"
        +       ", E_OK_KAN_SET_SISN CK"
        +     " WHERE"
        +       " XU.A_XFER_ID = X.A_XFER_ID"
        +       " AND XU.A_BILL_ID = ?"
        +       " AND XU.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        +       " AND CK.A_TERM_ID = ?"
        +       " AND CK.A_SISNKAI_CD = XU.A_SISNKAI_CD"
        +     "))"
        +     " OR"
        +     " (EXISTS"
        +     "(SELECT 1"
        +     " FROM"
        +       " E_SOTI S"
        +       ", E_OK_KAN_SET_SISN CK"
        +     " WHERE"
        +       " S.A_XFER_ID = X.A_XFER_ID"
        +       " AND S.A_BILL_ID = ?"
        +       " AND S.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        +       " AND CK.A_TERM_ID = ?"
        +       " AND CK.A_SISNKAI_CD = S.A_SISNKAI_CD"
        +     "))"
        +   ")"
        +   " AND K.A_KEIHO_ID = KK.A_KEIHO_ID"
        +   " AND TM.A_KEIHO_ID(+) = KK.A_KEIHO_ID"
        +   " AND TM.A_HE_HU_FLG(+) = " + HeHuFlgConstants.GENERATING
        +   " AND MC.A_MULTCODE_ID(+) = " + MultipurpCodeManager.ALARM_SBT_DETAIL
        +   " AND MC.A_CODE_PROP(+) = K.A_KEIHO_SIST_CD"
        +   " AND MC.A_YUKO_FROM_DT(+) <= SYSDATE"
        +   " AND MC.A_YUKO_END_DT(+) > SYSDATE"
        + " ORDER BY SOTI_ID",

        // (c)情報転送装置ユニットに発生中の通信異常警報
        "SELECT "
        + HINT
        +   " KK.A_SOTI_ID SOTI_ID"
        +   ", K.A_KEIHO_SIBT_CD KEIHO_SIBT_CD"
        +   ", K.A_KEIHO_SIST_CD KEIHO_SIST_CD"
        +   ", MC.A_CODE_PROP2 CLASS_TYPE"
        +   ", TM.A_HE_HU_FLG HE_HU_FLG"
        + " FROM"
        +   " E_KEIHO_KANREN KK"
        +   ", E_KANSI_KEIHOSBT KKS"
        +   ", E_XFERUNIT XU"
        +   ", E_SOTI S"
        +   ", E_OK_KAN_SET_SISN CK"
        +   ", E_KEIHO K"
        +   ", E_TUSHIN_MNG TM"
        +   ", E_MULTIPURP_CODE MC"
        + " WHERE"
        +   " KK.A_BILL_ID = ?"
        +   " AND KK.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE
        +   " AND KK.A_MB_FLG = " + MbFlgConstants.M
        +   " AND KKS.A_TERM_ID = ?"
        +   " AND KKS.A_USERKBN_CD = " + UserDivCdConstants.CUSTOMER_USER
        +   " AND KKS.A_KEIHOUSBT_CD = KK.A_KEIHOUSBT_CD"
        +   " AND XU.A_XFERUNIT_ID = KK.A_SOTI_ID"
        +   " AND XU.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        +   " AND S.A_XFERUNIT_ID = XU.A_XFERUNIT_ID"
        +   " AND S.A_BILL_ID = ?"
        +   " AND S.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        +   " AND CK.A_TERM_ID = ?"
        +   " AND CK.A_SISNKAI_CD = S.A_SISNKAI_CD"
        +   " AND K.A_KEIHO_ID = KK.A_KEIHO_ID"
        +   " AND TM.A_KEIHO_ID(+) = KK.A_KEIHO_ID"
        +   " AND TM.A_HE_HU_FLG(+) = " + HeHuFlgConstants.GENERATING
        +   " AND MC.A_MULTCODE_ID(+) = " + MultipurpCodeManager.ALARM_SBT_DETAIL
        +   " AND MC.A_CODE_PROP(+) = K.A_KEIHO_SIST_CD"
        +   " AND MC.A_YUKO_FROM_DT(+) <= SYSDATE"
        +   " AND MC.A_YUKO_END_DT(+) > SYSDATE"
        + " ORDER BY SOTI_ID",
    };

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public CustTermComAlarmCommTrblInfoGetDAO(String newUserId) {
        userId = newUserId;
    }

    /**
     * <p>[概 要] 検索処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param bo ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public Collection select(DBConnection conn, IBusinessObject bo) throws SQLException {

        PreparedStatement ps = null;
        ResultSet rs = null;

        try {

            List list = new ArrayList();

            for (int i = 0; i < SQL.length; i++) {
                ps = conn.prepareStatement(SQL[i]);
                setParameter(ps, bo, i);
                rs = ps.executeQuery();
                list = getResult(rs, list);
                // 故障管理ID:0001477 追加開始
                if (rs != null) {
                    try {
                        rs.close();
                    } catch (SQLException e) {
                        writeWarningLog(e);
                    }
                }
                if (ps != null) {
                    try {
                        ps.close();
                    } catch (SQLException e) {
                        writeWarningLog(e);
                    }
                }
                // 故障管理ID:0001477 追加終了
            }

            return list;

        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
            if (ps != null) {
                try {
                    ps.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
        }
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @param i SQLのインデックス
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo, int i) throws SQLException {

        IComAlarmBilStatGetBO paramBO = (IComAlarmBilStatGetBO) bo;

        int index = 1;

        switch (i) {
        case 0:
            // パターン 1(a)
            ps.setString(index++, paramBO.getBillId());
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getBillId());
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getBillId());
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getBillId());
            ps.setString(index++, paramBO.getTermId());
            break;
        case 1:
            // パターン 1(b)
            ps.setString(index++, paramBO.getBillId());
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getBillId());
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getBillId());
            ps.setString(index++, paramBO.getTermId());
            break;
        case 2:
            // パターン 1(c)
            ps.setString(index++, paramBO.getBillId());
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getBillId());
            ps.setString(index++, paramBO.getTermId());
            break;
        case 3:
            // パターン 1(d)
            ps.setString(index++, paramBO.getBillId());
            ps.setString(index++, paramBO.getTermId());
            // CWK2-0146 SI4 追加開始
            ps.setString(index++, paramBO.getTermId());
            // CWK2-0146 SI4 追加終了
            break;
        case 4:
            // パターン 2(a)
            ps.setString(index++, paramBO.getBillId());
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getBillId());
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getBillId());
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getBillId());
            ps.setString(index++, paramBO.getTermId());
            break;
        case 5:
            // パターン 2(b)
            ps.setString(index++, paramBO.getBillId());
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getBillId());
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getBillId());
            ps.setString(index++, paramBO.getTermId());
            break;
        case 6:
            // パターン 2(c)
            ps.setString(index++, paramBO.getBillId());
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getBillId());
            ps.setString(index++, paramBO.getTermId());
            break;
        default:
            // ありえない
        }

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @param list 検索結果格納リスト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private List getResult(ResultSet rs, List list) throws SQLException {

        ResultSetWrap rsw = new ResultSetWrap(rs);

        while (rsw.next()) {

            // 共有警報（通信異常）情報取得結果
            ComAlarmCommTrblInfoGetRsltBO rsltBO = new ComAlarmCommTrblInfoGetRsltBO();

            // 監視装置ID
            rsltBO.setSotiId(rsw.getString("SOTI_ID"));
            // 警報識別CD
            rsltBO.setKeihoSibtCd(rsw.getInt("KEIHO_SIBT_CD"));
            // 警報識別詳細CD
            rsltBO.setKeihoSistCd(rsw.getIntNull("KEIHO_SIST_CD"));
            // コード属性2
            rsltBO.setCodeProp2(rsw.getString("CLASS_TYPE"));
            // 発生・復旧フラグ
            rsltBO.setHeHuFlg(rsw.getIntNull("HE_HU_FLG"));

            list.add(rsltBO);
        }

        return list;
    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(Exception e) {
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(userId);
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
    }
}

/*
 * $Log: CustTermComAlarmCommTrblInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */