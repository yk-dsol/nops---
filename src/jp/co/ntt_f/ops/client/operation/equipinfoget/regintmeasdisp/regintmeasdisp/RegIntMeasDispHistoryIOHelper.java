package jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.text.SimpleDateFormat;
import java.util.Date;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.operation.common.util.misc.InputHistoryFileManager;
import jp.co.nttcom.parts.io.ComwareConfigAccessException;
import jp.co.nttcom.parts.io.ConfigInformation;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 定間隔計測表示入力履歴ファイル入出力の補助を行うクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, JClass 6.3</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
final class RegIntMeasDispHistoryIOHelper {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasDispHistoryIOHelper.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(RegIntMeasDispHistoryIOHelper.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "定間隔計測表示入力履歴ファイル入出力";

    /**
     * フラグ ON を示します。
     */
    private static final char FLAG_ON = '1';

    /**
     * フラグ OFF を示します。
     */
    private static final char FLAG_OFF = '0';

    /**
     * 入力履歴ファイルの入出力に失敗した場合に出力するダイアログのメッセージＩＤです。
     */
    private static final String INPUT_HISTORY_ERROR = "CZ00021";

    /**
     * 入力履歴ファイルの入出力に失敗した場合に出力するダイアログの埋め込み文字列です。
     */
    private static final String[] INPUT_HISTORY_FILE = {"入力履歴"};

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private RegIntMeasDispHistoryIOHelper() {

    }

    /**
     * <p>[概 要] 定間隔計測表示入力履歴ファイル入力処理を行いそのファイルの情報のイベント処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param regIntMeasDispCL 定間隔計測表示画面
     */
    static synchronized void inputFile(RegIntMeasDispCL regIntMeasDispCL) {

        MHH.debug("定間隔計測表示入力履歴ファイル入出力 入力処理開始");

        // IOのスレッドの同期を取るため synchronized static

        try {
            ConfigInformation configInfo = InputHistoryFileManager
                .inputLoadConfig(regIntMeasDispCL,
                    InputHistoryFileManager.REGINTMEASDISP_FILE);

            if (InputHistoryFileManager.isUsable(configInfo)) {
                // 東西ＯＰＣ識別ＣＤ
                int opssbtCd = Integer.parseInt(configInfo
                    .getParameter(InputHistoryFileManager.KEY_OPCSBTCD));

                // ビルＩＤ
                String billId = configInfo
                    .getParameter(InputHistoryFileManager.KEY_BILLID);

                FilterObject filterObject = new FilterObject();

                // 設置フロアＣＤ
                int floorCd = Integer.parseInt(configInfo
                    .getParameter(InputHistoryFileManager.KEY_FLOORCD));
                filterObject.setSelectedFloorCd(floorCd);

                // システム番号
                String systemNum = configInfo
                    .getParameter(InputHistoryFileManager.KEY_SYSTEMNO);
                filterObject.setSelectedSystemNum(systemNum);

                // 供給先ＣＤ
                int supplyCd = Integer.parseInt(configInfo
                    .getParameter(InputHistoryFileManager.KEY_KYOKYUCD));
                filterObject.setSelectedSupplyCd(supplyCd);

                // 資産管理会社ＣＤ
                int sisnkaiCd = Integer.parseInt(configInfo
                    .getParameter(InputHistoryFileManager.KEY_SISNKAICD));
                filterObject.setSelectedSisnkaiCd(sisnkaiCd);

                // 設備フィルタオプション
                int equipFilterOption = Integer.parseInt(configInfo
                    .getParameter(InputHistoryFileManager.KEY_SETUBIFILTER));
                filterObject.setEquipFilterOption(equipFilterOption);

                // 設備群ＣＤ
                int sotignCd = Integer.parseInt(configInfo
                    .getParameter(InputHistoryFileManager.KEY_SOTIGNCD));
                filterObject.setSelectedSotignCd(sotignCd);

                // 設備フィルタ・設備・号器の監視装置ＩＤ
                String sotiId = configInfo
                    .getParameter(InputHistoryFileManager.KEY_SOTIID);
                filterObject.setSelectedEquipGokiDivId(sotiId);

                // 蓄電池・エンジン設備
                boolean[] strgbatEngEquip = toFlagArray(configInfo
                    .getParameter(InputHistoryFileManager.KEY_ENGBATSBT));
                filterObject.setStrgbatSupplyEquip(strgbatEngEquip[0]);
                filterObject.setEngEquip(strgbatEngEquip[1]);

                // Ｍ系・簡易ＲＥ識別フラグ
                int mREFlag = Integer.parseInt(configInfo
                    .getParameter(InputHistoryFileManager.KEY_MBFLG));
                filterObject.setMREFlag(mREFlag);

                // 収容種別
                int receptKind = Integer.parseInt(configInfo
                    .getParameter(InputHistoryFileManager.KEY_SYUSBT));
                filterObject.setReceptKind(receptKind);
                // 収容ビルＩＤ
                String receptBillId = configInfo
                    .getParameter(InputHistoryFileManager.KEY_SYUBILLID);
                filterObject.setReceptBillId(billId, receptBillId);
                // 収容監視装置ＩＤ
                String receptDivId = configInfo
                    .getParameter(InputHistoryFileManager.KEY_SYUSOTIID);
                filterObject.setReceptDivId(receptDivId);
                // 設備状態選択有無
                boolean[] setubiStatSelect = toFlagArray(configInfo
                    .getParameter(InputHistoryFileManager.KEY_SETUBISTATSELECT));
                filterObject.setEquipStat(setubiStatSelect[0]);
                // 設備状態
                // １バイト目：警報マスク中
                // ２バイト目：試験中
                // ３バイト目：新設中
                boolean[] setubiStat = toFlagArray(configInfo
                    .getParameter(InputHistoryFileManager.KEY_SETUBISTAT));

                filterObject.setAlarmMask(setubiStat[0]);
                filterObject.setTest(setubiStat[1]);
                filterObject.setNewT(setubiStat[2]);

                // 警報種別選択有無
                boolean[] keihouSbtSelect = toFlagArray(configInfo
                    .getParameter(InputHistoryFileManager.KEY_KEIHOUSBTSELECT));
                filterObject.setAlarmKind(keihouSbtSelect[0]);
                // 警報種別
                // １バイト目：ＳＭＪ
                // ２バイト目：ＭＪ
                // ３バイト目：通信異常
                // ４バイト目：停電
                // ５バイト目：ＭＮ
                // ６バイト目：ＳＴ
                // ７バイト目：ＵＳ
                // ８バイト目：ＤＩ
                boolean[] keihouSbt = toFlagArray(configInfo
                    .getParameter(InputHistoryFileManager.KEY_KEIHOUSBT));

                filterObject.setSmj(keihouSbt[0]);
                filterObject.setMj(keihouSbt[1]);
                filterObject.setCommTrbl(keihouSbt[2]);
                filterObject.setPowerfail(keihouSbt[3]);
                filterObject.setMn(keihouSbt[4]);
                filterObject.setSt(keihouSbt[5]);
                filterObject.setUs(keihouSbt[6]);
                filterObject.setDi(keihouSbt[7]);

                // 表示情報フィルタ
                // １バイト目：警報
                // ２バイト目：計測値
                // ３バイト目：蓄電池名称
                boolean[] dispInfoFilter = toFlagArray(configInfo
                    .getParameter(InputHistoryFileManager.KEY_DISPINFOFILTER));
                filterObject.setAlarm(dispInfoFilter[0]);
                filterObject.setMeasValue(dispInfoFilter[1]);
                filterObject.setStrgbatNm(dispInfoFilter[2]);
                SrchButtonBilPushEventThread eventThread = new SrchButtonBilPushEventThread(
                    regIntMeasDispCL, opssbtCd, billId, filterObject);
                eventThread.start();
            }
        } catch (NumberFormatException e) {

            // 念のためプリミティブ型に戻す場合にダイアログ表示
            // 日付フォーマットを取得
            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
            // ダイアログを生成
            BaseDialog dialog = BaseDialog.createDialog(regIntMeasDispCL,
                RegIntMeasDispCL.FUNCTION_NAME, sdf.format(new Date()),
                DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_WARNING, INPUT_HISTORY_ERROR,
                INPUT_HISTORY_FILE);

            // ダイアログを表示
            dialog.showDialog();

        } catch (ComwareConfigAccessException e) {

            // InputHistoryFileManager でファイルダイアログ表示されるので
            // 何も行わない。
        }

        MHH.debug("定間隔計測表示入力履歴ファイル入出力 入力処理終了");
    }

    /**
     * <p>[概 要] 定間隔計測表示入力履歴ファイルを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param regIntMeasDispCL 定間隔計測表示画面
     * @param userInputMemory ユーザ入力保持情報
     * @param filterObject 定間隔計測表示画面のフィルタ項目オジェクト
     * @throws ComwareConfigAccessException ファイル保存に失敗した場合
     */
    static synchronized void outputFile(RegIntMeasDispCL regIntMeasDispCL,
        UserInputMemory userInputMemory, FilterObject filterObject)
        throws ComwareConfigAccessException {

        MHH.debug("定間隔計測表示入力履歴ファイル入出力 出力処理開始");

        ConfigInformation configInfo = new ConfigInformation();

        if (userInputMemory == null || filterObject == null) {
            return;
        }

        // 東西ＯＰＣ識別ＣＤ
        configInfo.setParameter(InputHistoryFileManager.KEY_OPCSBTCD, String
            .valueOf(userInputMemory.getOpssbtCd()));
        // ビルＩＤ
        configInfo.setParameter(InputHistoryFileManager.KEY_BILLID,
            userInputMemory.getBillId());

        // 設置フロアＣＤ
        int floorCd = filterObject.getSelectedFloorCd();
        configInfo.setParameter(InputHistoryFileManager.KEY_FLOORCD, String
            .valueOf(floorCd));

        // システム番号
        String systemNum = filterObject.getSelectedSystemNum();

        configInfo
            .setParameter(InputHistoryFileManager.KEY_SYSTEMNO, systemNum);

        // 供給先ＣＤ
        int supplyCd = filterObject.getSelectedSupplyCd();

        configInfo.setParameter(InputHistoryFileManager.KEY_KYOKYUCD, String
            .valueOf(supplyCd));

        // 資産管理会社ＣＤ
        int sisnkaiCd = filterObject.getSelectedSisnkaiCd();

        configInfo.setParameter(InputHistoryFileManager.KEY_SISNKAICD, String
            .valueOf(sisnkaiCd));

        // 設備フィルタオプション
        int equipFilterOption = filterObject.getEquipFilterOption();
        configInfo.setParameter(InputHistoryFileManager.KEY_SETUBIFILTER,
            String.valueOf(equipFilterOption));

        // 設備群ＣＤ
        int sotignCd = filterObject.getSelectedSotignCd();

        configInfo.setParameter(InputHistoryFileManager.KEY_SOTIGNCD, String
            .valueOf(sotignCd));

        // 設備フィルタ・設備・号器の監視装置ＩＤ
        String sotiId = filterObject.getSelectedEquipGokiDivId();
        configInfo.setParameter(InputHistoryFileManager.KEY_SOTIID, sotiId);

        // 蓄電池・エンジン設備
        String strgbatEngEquip = toFlagString(new boolean[] {
            filterObject.isStrgbatSupplyEquip(), filterObject.isEngEquip()});
        configInfo.setParameter(InputHistoryFileManager.KEY_ENGBATSBT,
            strgbatEngEquip);
        // Ｍ系・簡易ＲＥ識別フラグ
        int mREFlag = filterObject.getMREFlag();
        configInfo.setParameter(InputHistoryFileManager.KEY_MBFLG, String
            .valueOf(mREFlag));

        // 収容種別
        int receptKind = filterObject.getReceptKind();
        configInfo.setParameter(InputHistoryFileManager.KEY_SYUSBT, String
            .valueOf(receptKind));
        // 収容ビルＩＤ
        String receptBillId = filterObject.getReceptBillId();
        configInfo.setParameter(InputHistoryFileManager.KEY_SYUBILLID,
            receptBillId);

        // 収容監視装置ＩＤ
        String receptDivId = filterObject.getReceptDivId();
        configInfo.setParameter(InputHistoryFileManager.KEY_SYUSOTIID,
            receptDivId);

        // 設備状態選択有無
        boolean setubiStatSelect = filterObject.isEquipStat();
        configInfo.setParameter(InputHistoryFileManager.KEY_SETUBISTATSELECT,
            String.valueOf(setubiStatSelect ? FLAG_ON : FLAG_OFF));

        // 設備状態
        // １バイト目：警報マスク中
        // ２バイト目：試験中
        // ３バイト目：新設中
        String setubiStat = toFlagString(new boolean[] {
            filterObject.isAlarmMask(), filterObject.isTest(),
            filterObject.isNewT()});
        configInfo.setParameter(InputHistoryFileManager.KEY_SETUBISTAT,
            setubiStat);

        // 警報種別選択有無
        boolean keihouSbtSelect = filterObject.isAlarmKind();
        configInfo.setParameter(InputHistoryFileManager.KEY_KEIHOUSBTSELECT,
            String.valueOf(keihouSbtSelect ? FLAG_ON : FLAG_OFF));

        // 警報種別
        // １バイト目：ＳＭＪ
        // ２バイト目：ＭＪ
        // ３バイト目：通信異常
        // ４バイト目：停電
        // ５バイト目：ＭＮ
        // ６バイト目：ＳＴ
        // ７バイト目：ＵＳ
        // ８バイト目：ＤＩ
        String keihouSbt = toFlagString(new boolean[] {filterObject.isSmj(),
            filterObject.isMj(), filterObject.isCommTrbl(),
            filterObject.isPowerfail(), filterObject.isMn(),
            filterObject.isSt(), filterObject.isUs(), filterObject.isDi()});
        configInfo.setParameter(InputHistoryFileManager.KEY_KEIHOUSBT,
            keihouSbt);

        // 表示情報フィルタ
        // １バイト目：警報
        // ２バイト目：計測値
        // ３バイト目：蓄電池名称
        String dispInfoFilter = toFlagString(new boolean[] {
            filterObject.isAlarm(), filterObject.isMeasValue(),
            filterObject.isStrgbatNm()});
        configInfo.setParameter(InputHistoryFileManager.KEY_DISPINFOFILTER,
            dispInfoFilter);

        InputHistoryFileManager.storeConfig(regIntMeasDispCL,
            InputHistoryFileManager.REGINTMEASDISP_FILE, configInfo);
        MHH.debug("定間隔計測表示入力履歴ファイル入出力 出力処理終了");
    }

    /**
     * <p>[概 要] フラグ文字列をフラグの配列に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param flagString フラグ文字列
     * @return フラグの配列
     */
    private static boolean[] toFlagArray(String flagString) {

        int length = 0;
        if (flagString != null) {
            length = flagString.length();
        }
        boolean[] flagArray = new boolean[length];
        for (int i = 0; i < length; i++) {
            flagArray[i] = (flagString.charAt(i) == FLAG_ON);
        }
        return flagArray;
    }

    /**
     * <p>[概 要] フラグの配列をフラグ文字列に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param flagArray フラグの配列
     * @return フラグ文字列
     */
    private static String toFlagString(boolean[] flagArray) {

        int length = 0;
        if (flagArray != null) {
            length = flagArray.length;
        }
        StringBuffer flagString = new StringBuffer(length);
        for (int i = 0; i < length; i++) {
            flagString.append(flagArray[i] ? FLAG_ON : FLAG_OFF);
        }
        return flagString.toString();
    }
}

/*
 * $Log: RegIntMeasDispHistoryIOHelper.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */