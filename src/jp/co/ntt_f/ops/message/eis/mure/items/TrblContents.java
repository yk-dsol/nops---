package jp.co.ntt_f.ops.message.eis.mure.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractShortItem;
import jp.co.ntt_f.ops.base.message.eis.IValidatable;

/**
 * <p>[概要] 異常内容を表現します。</p>
 * <p>[詳細] 特にありません。</p>
 * <p>[備考] 異常内容は MURE/IMREによって設定される項目であり、通信サーバ上の
 *           業務プログラムは常に値を参照するのみとなります。
 *           このため、このクラスでは明示的な初期値を与えることが可能となる
 *           コンストラクタは提供しません。</p>
 * <p>[環境] Java2SDK 1.4.2,Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
public final class TrblContents extends AbstractShortItem implements IValidatable {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TrblContents.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * データメモリ基板異常を示す値です。
     */
    private static final short FLG_DATA_MEMORY_BASE_ERROR = (short)1;

    /**
     * 入出力基板異常を示す値です。
     */
    private static final short FLG_IO_BASE_ERROR = (short)2;

    /**
     * LAN対応装置用制御基板異常を示す値です。
     */
    private static final short FLG_LAN_EQUIP_BASE_ERROR = (short)3;

    /**
     * 情報転送装置用制御基板異常を示す値です。
     */
    private static final short FLG_INFO_TRANS_CTRL_BASE_ERROR = (short)4;

    /**
     * RS422対応装置用制御基板異常を示す値です。
     */
    private static final short FLG_RS422CTRL_BASE_ERROR = (short)5;

    /**
     * 通信制御基板異常を示す値です。
     */
    private static final short FLG_COMMCTRL_BASE_ERROR = (short)6;

    /**
     * 通信接続基板異常を示す値です。
     */
    private static final short FLG_COMMCONNECT_BASE_ERROR = (short)7;

    /**
     * 地気計測処理基板異常を示す値です。
     */
    private static final short FLG_GRANDMEAS_PROC_BASE_ERROR = (short)8;

    /**
     * 地気入力基板異常を示す値です。
     */
    private static final short FLG_GRANDINPUT_BASE_ERROR = (short)9;

    /**
     * 計測入力基板異常を示す値です。
     */
    private static final short FLG_MEASINPUT_BASE_ERROR = (short)10;

    /**
     * 時計設定範囲異常を示す値です。
     */
    private static final short FLG_TIMESETUP_RANGE_ERROR = (short)11;

    /**
     * 時計設定取得範囲異常を示す値です。
     */
    private static final short FLG_TIMESETUP_RANGEGET_ERROR = (short)12;

    /**
     * 時計ＩＣ書き込み異常を示す値です。
     */
    private static final short FLG_TIMEICWRITE_ERROR = (short)13;

    /**
     * 旧管理エリア動作を示す値です。
     */
    private static final short FLG_OLDMANAGE_AREA = (short)14;

    /**
     * 管理エリア更新異常を示す値です。
     */
    private static final short FLG_MANAGEAREA_UPD_ERROR = (short)15;

    /**
     * 初期データ採取タイムアウトを示す値です。
     */
    private static final short FLG_INITDATAGET_TIMEOUT = (short)16;

    /**
     * プログラム異常を示す値です。
     */
    private static final short FLG_PROGRUM_ERROR = (short)17;

    /**
     * Nullオブジェクトです。
     */
    public static final TrblContents NULL = new TrblContents();

    /**
     * データメモリ基板異常を示すインスタンスです。
     */
    public static final TrblContents DATA_MEMORY_BASE_ERROR = new TrblContents(FLG_DATA_MEMORY_BASE_ERROR);

    /**
     * 入出力基板異常を示すインスタンスです。
     */
    public static final TrblContents I_O_BASE_ERROR = new TrblContents(FLG_IO_BASE_ERROR);

    /**
     * LAN対応装置用制御基板異常を示すインスタンスです。
     */
    public static final TrblContents LAN_EQUIP_BASE_ERROR = new TrblContents(FLG_LAN_EQUIP_BASE_ERROR);

    /**
     * 情報転送装置用制御基板異常を示すインスタンスです。
     */
    public static final TrblContents INFO_TRANS_CTRL_BASE_ERROR = new TrblContents(FLG_INFO_TRANS_CTRL_BASE_ERROR);

    /**
     * RS４２２対応装置用制御基板異常を示すインスタンスです。
     */
    public static final TrblContents RS422_CTRL_BASE_ERROR = new TrblContents(FLG_RS422CTRL_BASE_ERROR);

    /**
     * 通信制御基板異常を示すインスタンスです。
     */
    public static final TrblContents COMM_CTRL_BASE_ERROR = new TrblContents(FLG_COMMCTRL_BASE_ERROR);

    /**
     * 通信接続基板異常を示すインスタンスです。
     */
    public static final TrblContents COMM_CONNECT_BASE_ERROR = new TrblContents(FLG_COMMCONNECT_BASE_ERROR);

    /**
     * 地気計測処理基板異常を示すインスタンスです。
     */
    public static final TrblContents GRAND_MEAS_PROC_BASE_ERROR = new TrblContents(FLG_GRANDMEAS_PROC_BASE_ERROR);

    /**
     * 地気入力基板異常を示すインスタンスです。
     */
    public static final TrblContents GRAND_INPUT_BASE_ERROR = new TrblContents(FLG_GRANDINPUT_BASE_ERROR);

    /**
     * 計測入力基板異常を示すインスタンスです。
     */
    public static final TrblContents MEAS_INPUT_BASE_ERROR = new TrblContents(FLG_MEASINPUT_BASE_ERROR);

    /**
     * 時計設定範囲異常を示すインスタンスです。
     */
    public static final TrblContents TIME_SETUP_RANGE_ERROR = new TrblContents(FLG_TIMESETUP_RANGE_ERROR);

    /**
     * 時計設定範囲取得異常を示すインスタンスです。
     */
    public static final TrblContents TIME_SETUP_RANGE_GET_ERROR = new TrblContents(FLG_TIMESETUP_RANGEGET_ERROR);

    /**
     * 時計IC書き込み異常を示すインスタンスです。
     */
    public static final TrblContents TIME_IC_WRITE_ERROR = new TrblContents(FLG_TIMEICWRITE_ERROR);

    /**
     * 旧管理エリア動作を示すインスタンスです。
     */
    public static final TrblContents OLD_MANAGE_AREA = new TrblContents(FLG_OLDMANAGE_AREA);

    /**
     * 管理エリア更新異常を示すインスタンスです。
     */
    public static final TrblContents MANAGE_AREA_UPD_ERROR = new TrblContents(FLG_MANAGEAREA_UPD_ERROR);

    /**
     * 初期データ採取タイムアウトを示すインスタンスです。
     */
    public static final TrblContents  INIT_DATA_GET_TIMEOUT = new TrblContents(FLG_INITDATAGET_TIMEOUT);

    /**
     * プログラム異常を示すインスタンスです。
     */
    public static final TrblContents PROGRUM_ERROR = new TrblContents(FLG_PROGRUM_ERROR);

    /**
     * <p>[概要] コンストラクタです。</p>
     * <p>[詳細] 特にありません。</p>
     * <p>[備考] 特にありません。</p>
     */
    public TrblContents() {
        super();
    }
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param trblContents 異常内容
     */
    public TrblContents(short trblContents) {
        super(trblContents);
    }

    /**
     * <p>[概 要] エラー内容がデータメモリ基板異常であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データメモリ基板異常なら true、そうでなければ false
     */
    public boolean isDataBaseMemoryError() {
        return (value == FLG_DATA_MEMORY_BASE_ERROR);
    }

    /**
     * <p>[概 要] エラー内容が入出力基板異常であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 入出力基板異常なら true、そうでなければ false
     */
    public boolean isIOBaseError() {
        return (value == FLG_IO_BASE_ERROR);
    }

    /**
     * <p>[概 要] エラー内容がLAN対応装置用制御基板異常であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return LAN対応装置用制御基板異常なら true、そうでなければ false
     */
    public boolean isLanEquipBaseError() {
        return (value == FLG_LAN_EQUIP_BASE_ERROR);
    }

    /**
     * <p>[概 要] エラー内容が情報転送装置用制御基板異常であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置用制御基板異常なら true、そうでなければ false
     */
    public boolean isInfoTransCtrlBaseError() {
        return (value == FLG_INFO_TRANS_CTRL_BASE_ERROR);
    }

    /**
     * <p>[概 要] エラー内容がRS422対応装置用制御基板異常であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return RS422対応装置用制御基板異常なら true、そうでなければ false
     */
    public boolean isRS422CtrlBaseError() {
        return (value == FLG_RS422CTRL_BASE_ERROR);
    }

    /**
     * <p>[概 要] エラー内容が通信制御基板異常であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信制御基板異常なら true、そうでなければ false
     */
    public boolean isCommCtrlBaseError() {
        return (value == FLG_COMMCTRL_BASE_ERROR);
    }

    /**
     * <p>[概 要] エラー内容が通信接続基板異常であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信接続基板異常なら true、そうでなければ false
     */
    public boolean isCommConnectBaseError() {
        return (value == FLG_COMMCONNECT_BASE_ERROR);
    }

    /**
     * <p>[概 要] エラー内容が地気計測処理基板異常であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 地気計測処理基板異常なら true、そうでなければ false
     */
    public boolean isGrandMeasProcBaseError() {
        return (value == FLG_GRANDMEAS_PROC_BASE_ERROR);
    }

    /**
     * <p>[概 要] エラー内容が地気入力基板異常であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 地気入力基板異常なら true、そうでなければ false
     */
    public boolean isGrandInputBaseError() {
        return (value == FLG_GRANDINPUT_BASE_ERROR);
    }

    /**
     * <p>[概 要] エラー内容が計測入力基板異常であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測入力基板異常なら true、そうでなければ false
     */
    public boolean isMeasInputBaseError() {
        return (value == FLG_MEASINPUT_BASE_ERROR);
    }

    /**
     * <p>[概 要] エラー内容が時計設定範囲異常であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時計設定範囲異常なら true、そうでなければ false
     */
    public boolean isTimeSetupRangeError() {
        return (value == FLG_TIMESETUP_RANGE_ERROR);
    }

    /**
     * <p>[概 要] エラー内容が時計設定取得範囲異常であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時計設定取得範囲異常なら true、そうでなければ false
     */
    public boolean isTimeSetupRangeGetError() {
        return (value == FLG_TIMESETUP_RANGEGET_ERROR);
    }

    /**
     * <p>[概 要] エラー内容が時計ＩＣ書き込み異常であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時計ＩＣ書き込み異常なら true、そうでなければ false
     */
    public boolean isTimeIcWriteError() {
        return (value == FLG_TIMEICWRITE_ERROR);
    }

    /**
     * <p>[概 要] エラー内容が旧管理エリア動作であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 旧管理エリア動作なら true、そうでなければ false
     */
    public boolean isOldManageArea() {
        return (value == FLG_OLDMANAGE_AREA);
    }

    /**
     * <p>[概 要] エラー内容が管理エリア更新異常であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 管理エリア更新異常なら true、そうでなければ false
     */
    public boolean isManageAreaUpdError() {
        return (value == FLG_MANAGEAREA_UPD_ERROR);
    }

    /**
     * <p>[概 要] エラー内容が初期データ採取タイムアウトであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初期データ採取タイムアウトなら true、そうでなければ false
     */
    public boolean isInitDataGetTimeout() {
        return (value == FLG_INITDATAGET_TIMEOUT);
    }

    /**
     * <p>[概 要] エラー内容がプログラム異常であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return プログラム異常なら true、そうでなければ false
     */
    public boolean isProgrumError() {
        return (value == FLG_PROGRUM_ERROR);
    }

    /**
     * <p>[概要] このクラスのインスタンスを生成します。</p>
     * <p>[詳細] 特にありません。</p>
     * <p>[備考] 特にありません。</p>
     * @return このクラスのインスタンス
     * @see jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem#newInstance()
     */
    protected AbstractAtomicItem newInstance() {
        return new TrblContents();
    }

    /**
     * <p>[概 要] 値が範囲内であるか判定します</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 範囲内なら true、範囲外なら false
     * @see jp.co.ntt_f.ops.base.message.eis.IValidatable#isValid()
     */
    public boolean isValid() {

        return (value == FLG_DATA_MEMORY_BASE_ERROR
                || value == FLG_IO_BASE_ERROR
                || value == FLG_LAN_EQUIP_BASE_ERROR
                || value == FLG_INFO_TRANS_CTRL_BASE_ERROR
                || value == FLG_RS422CTRL_BASE_ERROR
                || value == FLG_COMMCTRL_BASE_ERROR
                || value == FLG_COMMCONNECT_BASE_ERROR
                || value == FLG_GRANDMEAS_PROC_BASE_ERROR
                || value == FLG_GRANDINPUT_BASE_ERROR
                || value == FLG_MEASINPUT_BASE_ERROR
                || value == FLG_TIMESETUP_RANGE_ERROR
                || value == FLG_TIMESETUP_RANGEGET_ERROR
                || value == FLG_TIMEICWRITE_ERROR
                || value == FLG_OLDMANAGE_AREA
                || value == FLG_MANAGEAREA_UPD_ERROR
                || value == FLG_INITDATAGET_TIMEOUT
                || value == FLG_PROGRUM_ERROR);
    }

}

/*
 * $Log: TrblContents.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */