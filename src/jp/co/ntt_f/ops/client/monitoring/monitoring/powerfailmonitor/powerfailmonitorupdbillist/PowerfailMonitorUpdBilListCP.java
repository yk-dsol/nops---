package jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailmonitor.powerfailmonitorupdbillist;

import jp.co.ntt_f.ops.client.common.transitioncontrol.ITransitionControlData;
import jp.co.ntt_f.ops.client.common.transitioncontrol.NotSupportedException;

/**
 * <p>[概 要] 停電監視更新ビル一覧受取パラメータです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/16 v2_2-18 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/16 原口 雅則 初版
 */
public class PowerfailMonitorUpdBilListCP implements ITransitionControlData {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailMonitorUpdBilListCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PowerfailMonitorUpdBilListCP() {
    }

    /**
     * <p>[概 要] 2重生成判定で使用する対応基本IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応基本ID
     * @throws NotSupportedException オペレーションをサポートしていない場合
     */
    public long getSupportBasicId() throws NotSupportedException {
        throw new NotSupportedException();
    }

    /**
     * <p>[概 要] 2重生成判定で使用する警報IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報ID
     * @throws NotSupportedException オペレーションをサポートしていない場合
     */
    public long getAlarmId() throws NotSupportedException {
        throw new NotSupportedException();
    }

    /**
     * <p>[概 要] 2重生成判定で使用するビルIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     * @throws NotSupportedException オペレーションをサポートしていない場合
     */
    public String getBilId() throws NotSupportedException {
        throw new NotSupportedException();
    }

    /**
     * <p>[概 要] 2重生成判定で使用する明細IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 明細ID
     * @throws NotSupportedException オペレーションをサポートしていない場合
     */
    public long getRowId() throws NotSupportedException {
        throw new NotSupportedException();
    }
}

/*
 * $Log: PowerfailMonitorUpdBilListCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
