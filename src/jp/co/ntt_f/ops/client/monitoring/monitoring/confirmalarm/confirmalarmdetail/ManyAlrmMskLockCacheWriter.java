package jp.co.ntt_f.ops.client.monitoring.monitoring.confirmalarm.confirmalarmdetail;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.monitoring.common.constants.DateFormatConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.KeihoSibtJudge;
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.UdgenScrDispFlgConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AbstractAlarmCacheWriter;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmCacheException;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.BillInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.ManyAlarmMaskInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.UdgenAlarmInfo;
import jp.co.ntt_f.ops.common.constants.ManyMaskFlgConstants;
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
// CWK2-0118 MA 削除行
//import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.monitoring.confirmalarm.confirmalarmdetail.ManyAlarmMaskBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 多発警報マスク設定処理のライターです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/09/04 CWK2-0118 MA 対応。
 *            2006/09/08 CWK2-0129 MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 久保 崇
 * @author 2006/09/04 原口 雅則 CWK2-0118 MA  対応
 * @author 2006/09/08 原口 雅則 CWK2-0129 MA  対応
 */
final class ManyAlrmMskLockCacheWriter extends AbstractAlarmCacheWriter {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ManyAlrmMskLockCacheWriter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(ManyAlrmMskLockCacheWriter.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected ManyAlrmMskLockCacheWriter() {
    }

    /**
     * <p>[概 要] 多発警報マスク中フラグに書き込みます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  writeHelper 警報キャッシュを更新する際に使用するヘルパーオブジェクト
     * @throws AlarmCacheException 警報キャッシュの書き込みに失敗した場合
     */
    public void writeCache(Object writeHelper) throws AlarmCacheException {
        // 多発警報マスク設定要求電文にキャスト
        ManyAlarmMaskBO manyAlarmMaskBO = (ManyAlarmMaskBO) writeHelper;

        // 多発情報マスク情報生成
        ManyAlarmMaskInfo manyAlarmMaskInfo = new ManyAlarmMaskInfo();
        try {
            // 設定日時設定
            manyAlarmMaskInfo.setChattSetMdt(this.formatStringToDate(manyAlarmMaskBO.getSysDate()));
        } catch (ParseException e) {
            throw new AlarmCacheException(e.getMessage(), e);
        }
        // 警報内容CD設定
        manyAlarmMaskInfo.setKeihouCd(manyAlarmMaskBO.getAlarmContentCD());
        // 警報種別CD設定
        manyAlarmMaskInfo.setKeihousbtCd(manyAlarmMaskBO.getAlarmKindCD());
        // 警報識別CD設定
        manyAlarmMaskInfo.setKeihoSibtCd(manyAlarmMaskBO.getAlarmJudgeCD());
        // 警報識別詳細CD設定
        manyAlarmMaskInfo.setKeihoSistCd(manyAlarmMaskBO.getAlarmJudgeDetailCD());
        // 監視装置ID設定
        manyAlarmMaskInfo.setSotiId(manyAlarmMaskBO.getMonitorEquipID());
        // ビルID設定
        manyAlarmMaskInfo.setBillId(manyAlarmMaskBO.getBuildID());
        // 発生保持警報ID設定
        manyAlarmMaskInfo.setGenSaveAlarmId(manyAlarmMaskBO.getGenID());
        // 復旧警報ID設定
        manyAlarmMaskInfo.setRestId(manyAlarmMaskBO.getRestID());
        // 東西OPC識別CD設定
        manyAlarmMaskInfo.setOpcSbtCd(manyAlarmMaskBO.getOpcSbtCd());

        // 多発警報マスク情報リストにマスク情報格納
        putManyAlarmMaskInfoList(manyAlarmMaskInfo);

        // ** 警報情報書き込み処理開始 ** //
        // 警報キャッシュからビルIDに該当するビル情報が存在するなら取得
        BillInfo billInfo = getBillInfo(manyAlarmMaskBO.getBuildID());

        if (billInfo == null) {
            // ビル情報が存在しなかった場合
            // デバック出力の場合
            if (MHH.isDebug()) {
                MHH.debug("ビルID【" + manyAlarmMaskBO.getBuildID() + "】に該当するビル情報が存在しません。");
            }
            return;
        }

        // 発生警報IDの警報情報取得
        AlarmInfo alarmInfo = billInfo.findAlarmInfoAt(manyAlarmMaskBO.getGenID());
        // CWK2-0129 MA 追加開始
        if (alarmInfo == null) {
            // 警報情報が存在しなかった場合
            if (MHH.isDebug()) {
                MHH.debug("発生警報ID【" + manyAlarmMaskBO.getGenID() + "】に該当する警報情報が存在しません。");
            }
            throw new AlarmNotExistsException();
        }
        // CWK2-0129 MA 追加終了
        // 警報情報の最新多発警報マスク中フラグに多発警報マスク中設定
        alarmInfo.setNewestManyMaskFlg(ManyMaskFlgConstants.MANY_MASK);

        // 多発警報マスク設定を行う場合は、
        // 発生系画面に発生情報を表示する必要があるため以下の処理を行なう。
        // CWK2-0118 MA 削除開始
        //if (alarmInfo.getRestId() != NullValueConstants.LONG_NULL) {
        // CWK2-0118 MA 削除終了

            if (alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DISP_NONE
                || alarmInfo.getUdgenScrDispFlg() == UdgenScrDispFlgConstants.DELETE_ALARM) {
                // 発生系画面に表示していた警報の場合
                // 発生中画面表示フラグを"表示する"に設定
                alarmInfo.setUdgenScrDispFlg(UdgenScrDispFlgConstants.DISP_YES);
                // 発生中警報情報件数加算処理
                incUdgenArmInf(billInfo.getUdgenAlarmInfo(), alarmInfo);
            }
        // CWK2-0118 MA 削除開始
        //}
        // CWK2-0118 MA 削除終了
    }

    /**
     * <p>[概 要] String型からDate型に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  strDate  String型の日付
     * @return Date型の日付
     * @throws ParseException 解析中の予期しないエラー
     */
    private Date formatStringToDate(String strDate) throws ParseException {

        // String→Dateに変換
        Date date = null;

        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DateFormatConstants.DATE_FORMAT);
        date = simpleDateFormat.parse(strDate);

        return date;

    }

    /**
     * <p>[概 要] 発生中警報情報の各項目を加算します。</p>
     * <p>[詳 細] 警報情報の発生中画面表示フラグを"表示する"に設定した時に呼び出されます。
     *            この処理で警報種別を判断し、該当項目の件数を加算します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param udgenAlarmInfo 警報キャッシュの発生中警報情報オブジェクト
     * @param alarmInfo 警報情報オブジェクト
     */
    private void incUdgenArmInf(UdgenAlarmInfo udgenAlarmInfo, AlarmInfo alarmInfo) {
        // 発生中警報情報加算処理呼び出し
        udgenAlarmInfo.incrementThis(alarmInfo.getMbFlg(), alarmInfo.getKeihousbtCd());

        // 停電(M系)警報発生日時設定処理
        if (alarmInfo.getMbFlg() == MbFlgConstants.M
                && KeihoSibtJudge.isPowerFailure(alarmInfo.getKeihousbtCd())) {
            // M系･簡易RE識別フラグがM系、かつ警報種別が停電の場合

            if (udgenAlarmInfo.getPowerFailMnGenDt() == null
                    || udgenAlarmInfo.getPowerFailMnGenDt().after(alarmInfo.getAlarmGenDt())) {
                // 警報発生日時が既存の日付より前の場合、設定
                // 停電（Ｍ系）発生日時
                udgenAlarmInfo.setPowerFailMnGenDt(alarmInfo.getAlarmGenDt());
                // 停電（Ｍ系）発生日時の警報日時識別設定
                udgenAlarmInfo.setGenKeihoDtSbt(alarmInfo.getGenKeihoDtSbt());
            }
        }

        // 警報発生日時設定処理
        if (udgenAlarmInfo.getAlarmGenDt() == null
                || udgenAlarmInfo.getAlarmGenDt().after(alarmInfo.getAlarmGenDt())) {
            // 警報発生日時が既存の日付より前の場合
            // 警報発生日時
            udgenAlarmInfo.setAlarmGenDt(alarmInfo.getAlarmGenDt());
        }
    }
}

/*
 * $Log: ManyAlrmMskLockCacheWriter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
