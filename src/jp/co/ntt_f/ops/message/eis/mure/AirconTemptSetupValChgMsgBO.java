package jp.co.ntt_f.ops.message.eis.mure;

import jp.co.ntt_f.ops.base.message.eis.AbstractEisMessage;
import jp.co.ntt_f.ops.base.message.eis.AbstractMureMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessageItem;
import jp.co.ntt_f.ops.base.message.eis.items.mure.MureCommonHeader;
import jp.co.ntt_f.ops.message.eis.common.items.ChNo;
import jp.co.ntt_f.ops.message.eis.common.items.REUANo;
import jp.co.ntt_f.ops.message.eis.common.items.ShoriNo;
import jp.co.ntt_f.ops.message.eis.common.items.Uketuke;
import jp.co.ntt_f.ops.message.eis.common.items.ZoneNo;
import jp.co.ntt_f.ops.message.eis.mure.group.AirconTemptSetupValChgMsgGroupList;
import jp.co.nttcom.raspberry.integration.systemconnection.IConnectionPathInfo;
//III-V1-4 対応 追加開始
import jp.co.nttcom.raspberry.integration.systemconnection.messagedefinition.MessageFormatInfo;
//III-V1-4 対応 追加終了


/**
 * <p>[概 要] 空調温度設定値変更依頼電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/05/12 III-V1-4 対応</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 原口 雅則
 * @author 2017/05/12 小池 弘幸 III-V1-4 変更
 */
public final class AirconTemptSetupValChgMsgBO extends AbstractMureMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AirconTemptSetupValChgMsgBO.java,v 1.2 2017/05/17 04:16:17 h-koike Exp $";

    /**
     * RE・UA 番号です。
     */
    private REUANo reUaNo = REUANo.NULL;

    /**
     * チャネル番号です。
     */
    private ChNo chNo = ChNo.NULL;

    /**
     * 処理番号です。
     */
    private ShoriNo shoriNo = ShoriNo.NULL;

    /**
     * ゾーン番号です。
     */
    private ZoneNo zoneNo = ZoneNo.NULL;

    /**
     * 受付結果です。
     */
    private Uketuke uketuke = Uketuke.NULL;

    /**
     * 繰り返し部のリストです。
     */
    private AirconTemptSetupValChgMsgGroupList groupList =
                                    new AirconTemptSetupValChgMsgGroupList();


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] this(<code>null</code>) へ処理を委譲します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AirconTemptSetupValChgMsgBO() {

        this(null);
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 接続パス情報を指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param pathInfo 接続パス情報
     */
    public AirconTemptSetupValChgMsgBO(IConnectionPathInfo pathInfo) {

        super(pathInfo);
    }


    /**
     * <p>[概 要] RE・UE 番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return RE・UE 番号
     */
    public REUANo getReUaNo() {

        return reUaNo;
    }

    /**
     * <p>[概 要] RE・UE 番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReUaNo RE・UE 番号
     */
    public void setReUaNo(REUANo newReUaNo) {

        reUaNo = newReUaNo;
    }

    /**
     * <p>[概 要] チャネル番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return チャネル番号
     */
    public ChNo getChNo() {

        return chNo;
    }

    /**
     * <p>[概 要] チャネル番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newChNo チャネル番号
     */
    public void setChNo(ChNo newChNo) {

        chNo = newChNo;
    }

    /**
     * <p>[概 要] 処理番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理番号
     */
    public ShoriNo getShoriNo() {

        return shoriNo;
    }

    /**
     * <p>[概 要] 処理番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newShoriNo 処理番号
     */
    public void setShoriNo(ShoriNo newShoriNo) {

        shoriNo = newShoriNo;
    }

    /**
     * <p>[概 要] ゾーン番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ゾーン番号
     */
    public ZoneNo getZoneNo() {

        return zoneNo;
    }

    /**
     * <p>[概 要] ゾーン番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newZoneNo ゾーン番号
     */
    public void setZoneNo(ZoneNo newZoneNo) {

        zoneNo = newZoneNo;
    }

    /**
     * <p>[概 要] 受付結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受付結果
     */
    public Uketuke getUketuke() {

        return uketuke;
    }

    /**
     * <p>[概 要] 受付結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUketuke 受付結果
     */
    public void setUketuke(Uketuke newUketuke) {

        uketuke = newUketuke;
    }

    /**
     * <p>[概 要] 繰り返し部のリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 繰り返し部のリスト
     */
    public AirconTemptSetupValChgMsgGroupList getGroupList() {
        return groupList;
    }

    /**
     * <p>[概 要] 繰り返し部のリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGroupList 繰り返し部のリストを
     */
    public void setGroupList(AirconTemptSetupValChgMsgGroupList newGroupList) {

        groupList = newGroupList;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append(super.toString());
        sb.append(", reUaNo = ");
        sb.append(reUaNo);
        sb.append(", chNo = ");
        sb.append(chNo);
        sb.append(", shoriNo = ");
        sb.append(shoriNo);
        sb.append(", zoneNo = ");
        sb.append(zoneNo);
        sb.append(", uketuke = ");
        sb.append(uketuke);
        sb.append(", groupList = ");
        sb.append(groupList);

        return new String(sb);

    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param pathInfo 接続パス情報
     * @return このクラスのインスタンス
     */
    protected AbstractEisMessage newInstance(IConnectionPathInfo pathInfo) {

        return new AirconTemptSetupValChgMsgBO(pathInfo);
    }


    /**
     * <p>[概 要] この電文オブジェクトのフォーマット情報を生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return この電文オブジェクトのフォーマット情報
     */
    protected IEisMessageItem[] getFormat() {

        return new IEisMessageItem[] {
                        commonHeader,
                        reUaNo,
                        chNo,
                        shoriNo,
                        zoneNo,
                        uketuke,
                        groupList
        };

    }


    /**
     * <p>[概 要] フォーマット情報に従って生成された電文項目オブジェクトの参照を
     *            更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param items 新しく生成された電文項目オブジェクトの配列
     */
    protected void updateItemReferences(IEisMessageItem[] items) {

        commonHeader = (MureCommonHeader) items[0];
        reUaNo    = (REUANo)    items[1];
        chNo      = (ChNo)      items[2];
        shoriNo   = (ShoriNo)   items[3];
        zoneNo    = (ZoneNo)    items[4];
        uketuke   = (Uketuke)   items[5];
        groupList = (AirconTemptSetupValChgMsgGroupList) items[6];

    }
    
    /**
     * <p>[概 要] 継承された抽象メソッドを実装します。</p>
     * <p>[詳 細] ポーティングにより追加した抽象メソッドであり、
     *            このメソッドを使用している箇所はありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/5/12 III-V1-4 追加</p>
     * @param paramMessageFormatInfo 未使用
     */
    public void setMessageFormatInfo(MessageFormatInfo paramMessageFormatInfo) {
        // 抽象メソッドを実装するのみとし、
        // メソッド内への処理の実装はしない。
    }
}

/*
 * $Log: AirconTemptSetupValChgMsgBO.java,v $
 * Revision 1.2  2017/05/17 04:16:17  h-koike
 * コーディング完了
 *
 */
