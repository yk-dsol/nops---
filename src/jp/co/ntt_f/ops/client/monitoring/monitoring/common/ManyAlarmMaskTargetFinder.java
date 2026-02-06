package jp.co.ntt_f.ops.client.monitoring.monitoring.common;

import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.AlarmInfo;
import jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage.IAlarmInfoFinder;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] 多発警報マスク解除の解除対象と同類の警報を抽出する条件です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 */
public final class ManyAlarmMaskTargetFinder implements IAlarmInfoFinder {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ManyAlarmMaskTargetFinder.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 警報種別CDです。
     */
    private int keihousbtCd = NullValueConstants.INT_NULL;

    /**
     * 警報内容CDです。
     */
    private int keihouCd = NullValueConstants.INT_NULL;

    /**
     * 警報識別CDです。
     */
    private int keihoSibtCd = NullValueConstants.INT_NULL;

    /**
     * 警報識別詳細CDです。
     */
    private int keihoSistCd = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ID
     * @param newKeihousbtCd 警報種別CD
     * @param newKeihouCd 警報内容CD
     * @param newKeihoSibtCd 警報識別CD
     * @param newkeihoSistCd 警報識別詳細CD
     */
    public ManyAlarmMaskTargetFinder(String newSotiId,
                                     int newKeihousbtCd,
                                     int newKeihouCd,
                                     int newKeihoSibtCd,
                                     int newkeihoSistCd) {
        this.sotiId = newSotiId;
        this.keihousbtCd = newKeihousbtCd;
        this.keihouCd = newKeihouCd;
        this.keihoSibtCd = newKeihoSibtCd;
        this.keihoSistCd = newkeihoSistCd;
    }

    /**
     * <p>[概 要] 指定された警報情報が抽出条件に一致するかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfo 警報情報
     * @return 抽出条件に一致する場合は true、そうでなければ false
     */
    public boolean isTargetAlarmInfo(AlarmInfo alarmInfo) {

        if (alarmInfo.getSotiId().equals(sotiId)
            && alarmInfo.getKeihousbtCd() == keihousbtCd
            && alarmInfo.getKeihouCd() == keihouCd
            && alarmInfo.getKeihoSibtCd() == keihoSibtCd
            && alarmInfo.getKeihoSistCd() == keihoSistCd) {
            // 監視装置IDが等価、かつ警報種別CDが等価、かつ警報内容CDが等価
            // かつ警報識別CDが等価、かつ警報識別詳細CDが等価の場合
            return true;
        }

        return false;

    }
}

/*
 * $Log: ManyAlarmMaskTargetFinder.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
