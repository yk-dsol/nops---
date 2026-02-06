package jp.co.ntt_f.ops.message.eis.common.items;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractAtomicItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractShortItem;
import jp.co.ntt_f.ops.base.message.eis.IValidatable;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;


/**
 * <p>[概 要] エラーコードを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] エラーコードは MURE/IMRE によって設定される項目であり、通信サーバ上の
 *            業務プログラムは常に値を参照するのみとなります。
 *            このため、このクラスでは明示的な初期値を与えることが可能となる
 *            コンストラクタは提供しません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
public final class ErrCd extends AbstractShortItem implements IValidatable {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ErrCd.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 異常なしを示す値です。
     */
    private static final short FLG_NORMAL = (short) 0;

    /**
     * 要求数オーバーを示す値です。
     */
    private static final short FLG_TOOMANYREQUESTS = (short) 1;

    /**
     * 該当装置なしを示す値です。
     */
    private static final short FLG_NOSUCHEQUIPMENT = (short) 2;

    /**
     * 該当 RE なしを示す値です。
     */
    private static final short FLG_NOSUCHRE = (short) 3;

    /**
     * 該当装置通信異常を示す値です。
     */
    private static final short FLG_EQUIPMENTCOMMUNICATIONERROR = (short) 4;

    /**
     * 該当 RE 通信異常を示す値です。
     */
    private static final short FLG_RECOMMUNICATIONERROR = (short) 5;

    /**
     * 装置無応答を示す値です。
     */
    private static final short FLG_UNAVAILABLEEQUIPMENT = (short) 6;

    /**
     * 業務規制中を示す値です。
     */
    private static final short FLG_OPERATIONWASREGULATED = (short) 7;

    /**
     * 業務排他を示す値です。
     */
    private static final short FLG_OPERATIONWASLOCKED = (short) 8;

    /**
     * システム警報試験不可を示す値です。
     */
    private static final short FLG_CANNOTTESTSYSTEMALARM = (short) 9;

    /**
     * シリアルＲＥ規制中を示す値です。
     */
    private static final short FLG_CEREAL_RE_REGULATED = (short) 0x000a;

    /**
     * その他を示す値です。
     */
    private static final short FLG_OTHERERROR = (short) 0x7fff;

    /**
     * Null オブジェクトです。
     */
    public static final ErrCd NULL = new ErrCd();

    /**
     * 異常なしを示すインスタンスです。
     */
    public static final ErrCd NORMAL = new ErrCd(FLG_NORMAL);

    /**
     * 要求数オーバーを示すインスタンスです。
     */
    public static final ErrCd TOO_MANY_REQUESTS = new ErrCd(FLG_TOOMANYREQUESTS);

    /**
     * 該当装置なしを示すインスタンスです。
     */
    public static final ErrCd NO_SUCH_EQUIPMENT = new ErrCd(FLG_NOSUCHEQUIPMENT);

    /**
     * 該当REなしを示すインスタンスです。
     */
    public static final ErrCd NO_SUCH_RE = new ErrCd(FLG_NOSUCHRE);

    /**
     * 該当装置通信異常を示すインスタンスです。
     */
    public static final ErrCd EQUIPMENT_COMMUNICATION_ERROR = new ErrCd(
                    FLG_EQUIPMENTCOMMUNICATIONERROR);

    /**
     * 該当RE通信異常を示すインスタンスです。
     */
    public static final ErrCd RE_COMMUNICATION_ERROR = new ErrCd(FLG_RECOMMUNICATIONERROR);

    /**
     * 装置無応答を示すインスタンスです。
     */
    public static final ErrCd UNAVAILABLE_EQUIPMENT = new ErrCd(FLG_UNAVAILABLEEQUIPMENT);

    /**
     * 業務規制中を示すインスタンスです。
     */
    public static final ErrCd OPERATION_WAS_REGULATED = new ErrCd(
                    FLG_OPERATIONWASREGULATED);

    /**
     * 業務排他を示すインスタンスです。
     */
    public static final ErrCd OPERATION_WAS_LOCKED = new ErrCd(FLG_OPERATIONWASLOCKED);

    /**
     * システム警報試験不可を示すインスタンスです。
     */
    public static final ErrCd CANNOT_TEST_SYSTEM_ALARM = new ErrCd(
                    FLG_CANNOTTESTSYSTEMALARM);

    /**
     * シリアルＲＥ規制中を示す値です。
     */
    public static final ErrCd CEREAL_RE_REGULATED = new ErrCd(FLG_CEREAL_RE_REGULATED);

    /**
     * その他を示すインスタンスです。
     */
    public static final ErrCd OTHER_ERROR = new ErrCd(FLG_OTHERERROR);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] デフォルトは null(0) です。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ErrCd() {

        super();
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 指定された初期値でインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param errCd エラーコード
     */
    public ErrCd(short errCd) {

        super(errCd);
    }


    /**
     * <p>[概 要] エラーコードが異常なしであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 異常なしなら true、そうでなければ false
     */
    public boolean isNormal() {

        return (value == FLG_NORMAL);
    }


    /**
     * <p>[概 要] エラーコードが要求数オーバーであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求数オーバーなら true、そうでなければ false
     */
    public boolean isTooManyRequests() {

        return (value == FLG_TOOMANYREQUESTS);
    }


    /**
     * <p>[概 要] エラーコードが該当装置なしであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 該当装置なしなら true、そうでなければ false
     */
    public boolean isNoSuchEquipment() {

        return (value == FLG_NOSUCHEQUIPMENT);
    }


    /**
     * <p>[概 要] エラーコードが該当 RE なしであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 該当 RE なしなら true、そうでなければ false
     */
    public boolean isNoSuchRe() {

        return (value == FLG_NOSUCHRE);
    }


    /**
     * <p>[概 要] エラーコードが該当装置通信異常であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 該当装置通信異常なら true、そうでなければ false
     */
    public boolean isEquipmentCommunicationError() {

        return (value == FLG_EQUIPMENTCOMMUNICATIONERROR);
    }


    /**
     * <p>[概 要] エラーコードが該当 RE 通信異常であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 該当 RE 通信異常なら true、そうでなければ false
     */
    public boolean isReCommunicationError() {

        return (value == FLG_RECOMMUNICATIONERROR);
    }


    /**
     * <p>[概 要] エラーコードが装置無応答であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置無応答なら true、そうでなければ false
     */
    public boolean isUnavailableEquipment() {

        return (value == FLG_UNAVAILABLEEQUIPMENT);
    }


    /**
     * <p>[概 要] エラーコードが業務規制中であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 業務規制中なら true、そうでなければ false
     */
    public boolean isOperationWasRegulated() {

        return (value == FLG_OPERATIONWASREGULATED);
    }


    /**
     * <p>[概 要] エラーコードが業務排他であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 業務排他なら true、そうでなければ false
     */
    public boolean isOperationWasLocked() {

        return (value == FLG_OPERATIONWASLOCKED);
    }


    /**
     * <p>[概 要] エラーコードがシステム警報試験不可であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return システム警報試験不可なら true、そうでなければ false
     */
    public boolean isCanNotTestSystemAlarm() {

        return (value == FLG_CANNOTTESTSYSTEMALARM);
    }


    /**
     * <p>[概 要] エラーコードがシリアルＲＥ規制中であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 該当装置通信異常なら true、そうでなければ false
     */
    public boolean isCerealReRegulated() {

        return (value == FLG_CEREAL_RE_REGULATED);
    }


    /**
     * <p>[概 要] エラーコードがその他であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return その他なら true、そうでなければ false
     */
    public boolean isOtherError() {

        return (value == FLG_OTHERERROR);
    }


    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractAtomicItem newInstance() {

        return new ErrCd();
    }


    /**
     * <p>[概 要] 値が範囲内であるか判定します</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 範囲内なら true、範囲外なら false
     * @see jp.co.ntt_f.ops.base.message.eis.IValidatable#isValid()
     */
    public boolean isValid() {

        return (value == FLG_NORMAL || value == FLG_TOOMANYREQUESTS
                        || value == FLG_NOSUCHEQUIPMENT || value == FLG_NOSUCHRE
                        || value == FLG_EQUIPMENTCOMMUNICATIONERROR
                        || value == FLG_RECOMMUNICATIONERROR
                        || value == FLG_UNAVAILABLEEQUIPMENT
                        || value == FLG_OPERATIONWASREGULATED
                        || value == FLG_OPERATIONWASLOCKED
                        || value == FLG_CANNOTTESTSYSTEMALARM
                        || value == FLG_CEREAL_RE_REGULATED || value == FLG_OTHERERROR);
    }


    /**
     * <p>[概 要] 値をDBの型として返します。</p>
     * <p>[詳 細] 値を16進数とした文字列表現を4文字になるよう左にゼロ埋めします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 値を表す文字列
     */
    public String toDBValue() {

        return StringUtil.leftPadding(Integer.toHexString(value).toUpperCase(), "0", 4);

    }
}

/*
 * $Log: ErrCd.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
