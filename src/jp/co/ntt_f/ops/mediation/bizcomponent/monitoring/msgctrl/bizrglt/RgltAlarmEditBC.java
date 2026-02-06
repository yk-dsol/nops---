package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.bizrglt;

import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoDtSbtFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.AbstractMonitorMediationBC;
import jp.co.ntt_f.ops.message.eis.node.group.AlarmInfoList;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 指定されたRE(1～n件)について、業務規制警報を編集して返します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/07/12 CWK2-0058 PT2 対応。</p>
 * <p>Copyright(c) 2005, 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 * @author 2006/07/12 鈴木 加奈 CWK2-0058 PT2 故障対応
 */
public final class RgltAlarmEditBC extends AbstractMonitorMediationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RgltAlarmEditBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 生成した業務規制警報のリストをコンテキストにマッピングするためのキーです。
     */
    public static final String RGLT_ALARM_LIST_KEY = "REGULATION_ALARM_LIST_KEY";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(RgltAlarmEditBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "業務規制警報編集処理";


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public RgltAlarmEditBC(BusinessComponentContext context) {
        super(context);
    }


    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        MHH.debug(FUNCTION_NAME + " 開始");


        // コンテキストの警報リストを初期化(nullクリア)しておきます。
        context.put(RGLT_ALARM_LIST_KEY, null);

        // DB接続を取り出します。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);


        // コンテキストから対象装置情報を取り出します。
        RgltREInfoBO reInfo = (RgltREInfoBO)context.get(RgltREInfoBO.RGLT_RE_KEY);

        if (MHH.isDebug()) {
            MHH.debug("業務規制対象装置情報: " + reInfo.toString());
        }

        // 対象装置のRE・UA番号がセットされていない場合:
        if (reInfo.getXferuaNoArray() == null
                || reInfo.getXferuaNoArray().length == 0) {

            // MURE配下のすべてのREを取得して、業務規制対象とします。
            reInfo = getXferuaNo(reInfo, conn);

            // ひとつも取得できなかった場合: 警告ログ出力の上、処理終了します。
            if (reInfo.getXferuaNoArray().length == 0) {

                String[] logMsg = {"情報転送装置 (情報転送装置UA)",
                        "センタ接続装置ID = " + reInfo.getCenterDivId()};
                writeNoDataLog(logMsg);

                return;
            }
        }


        // CWK2-0058 PT2 追加開始
        // 発生・復旧フラグが復旧の場合、警報日時識別に変化情報を設定します。
        if (reInfo.getHehuFlg() == HeHuFlgConstants.RESTORATION) {
            reInfo.setKeihodtSbt(KeihoDtSbtFlgConstants.CHG_INFO);
        }
        // CWK2-0058 PT2 追加終了
        // 業務規制対象REについて、警報の詳細情報を取得します。
        ArrayList ret = getRgltAlarm(reInfo, conn);

        // 警報が取得できないREが存在するかどうかを確認します。
        checkAlarmGet(reInfo, ret);


        // 取得した警報情報を警報リストにセットします。
        AlarmInfoList alarmList = new AlarmInfoList();

        for (int i = 0; i < ret.size(); i++) {

            RgltAlarmInfoBO row = (RgltAlarmInfoBO)ret.get(i);
            alarmList.add(row.getRgltAlarm());
        }

        // 警報リストをコンテキストにセットして返します。
        // 空の場合はセットしません。
        if (!alarmList.isEmpty()) {
            context.put(RGLT_ALARM_LIST_KEY, alarmList);
        }


        if (MHH.isDebug()) {
            MHH.debug(alarmList.toString());
        }

        MHH.debug(FUNCTION_NAME + " 終了");
    }

    /**
     * <p>[概 要] RE・UA番号を取得して、対象装置情報にセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reInfo 対象装置情報
     * @param conn DB接続
     * @return RE・UA番号をセットした対象MURE情報
     * @throws BusinessComponentException DBアクセスエラーが発生した場合
     */
    private RgltREInfoBO getXferuaNo(
            RgltREInfoBO reInfo,
            DBConnection conn) throws BusinessComponentException {

        // 検索処理を実行します。
        AbstractSelectDAO dao = new XferuaNoGetDAO();
        ArrayList ret = null;

        try {
            ret = (ArrayList)dao.select(conn, reInfo);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }


        // 取得したRE・UA番号を配列に落として、対象MURE情報にセットします。
        short[] xferuaNoArray = new short[ret.size()];

        for (int i = 0; i < ret.size(); i++) {
            xferuaNoArray[i] = ((Short)ret.get(i)).shortValue();
        }

        reInfo.setXferuaNoArray(xferuaNoArray);


        return reInfo;
    }

    /**
     * <p>[概 要] DBを検索して業務規制警報情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reInfo 対象装置情報
     * @param conn DB接続
     * @return 業務規制警報情報
     * @throws BusinessComponentException DBアクセスエラーが発生した場合
     */
    private ArrayList getRgltAlarm(
            RgltREInfoBO reInfo,
            DBConnection conn) throws BusinessComponentException {

        // 検索処理を実行します。
        ArrayList ret = null;
        AbstractSelectDAO dao = new RgltAlarmInfoGetDAO();

        try {
            ret = (ArrayList)dao.select(conn, reInfo);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }


        return ret;
    }

    /**
     * <p>[概 要] 要求されたREについて、警報が取得できたかどうかを確認します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reInfo 対象装置情報
     * @param ret 検索結果
     */
    private void checkAlarmGet(
            RgltREInfoBO reInfo,
            ArrayList ret) {

        // 要求に対して取得結果が不足する場合に確認します。
        short[] xferuaNoArray = reInfo.getXferuaNoArray();

        if (ret.size() < xferuaNoArray.length) {

            for (int reIndex = 0; reIndex < xferuaNoArray.length; reIndex++) {

                boolean notFoundFlg = true;
                short reqNo = xferuaNoArray[reIndex];   // 対象REのRE・UA番号

                for (int alarmIndex = 0; alarmIndex < ret.size(); alarmIndex++) {

                    RgltAlarmInfoBO row = (RgltAlarmInfoBO)ret.get(alarmIndex);
                    short retNo = row.getXferuaNo();   // 取得結果のRE・UA番号

                    if (retNo == reqNo) {
                        notFoundFlg = false;
                        break;
                    }
                }

                // 警報が取得できなかったREについて、警告ログを出力します。
                if (notFoundFlg) {

                    writeNoAlarmLog(reInfo.getCenterDivId(), reqNo);
                }
            }
        }
    }

    /**
     * <p>[概 要] 警報情報が取得できなかった場合のエラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param centerDivId センタ接続装置ID
     * @param xferuaNo RE・UA番号
     */
    private void writeNoAlarmLog(
            String centerDivId,
            short xferuaNo) {

        StringBuffer entityName = new StringBuffer();
        StringBuffer searchKey = new StringBuffer();

        // ログに対象テーブルを設定します。
        entityName.append("情報転送装置");
        entityName.append(", ビル");
        entityName.append(", 資産管理会社");
        entityName.append(", ブロック支店");
        entityName.append(", 県域支店");
        entityName.append(", サービスセンタ");
        entityName.append(", 設置フロア");
        entityName.append(", 資産管理事業所");
        entityName.append(", 通信異常");
        entityName.append(", 警報種別");

        // ログに検索キーを設定します。
        searchKey.append("センタ接続装置ID = ");
        searchKey.append(centerDivId);
        searchKey.append(", RE・UA番号 = ");
        searchKey.append(xferuaNo);


        String[] logMsg = {entityName.toString(), searchKey.toString()};
        writeNoDataLog(logMsg);
    }

}

/*
 * $Log: RgltAlarmEditBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
