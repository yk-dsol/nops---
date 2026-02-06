package jp.co.ntt_f.ops.message.eis.node;

import jp.co.nttcom.raspberry.integration.systemconnection.IConnectionPathInfo;
//III-V1-4 対応 追加開始
import jp.co.nttcom.raspberry.integration.systemconnection.messagedefinition.MessageFormatInfo;
//III-V1-4 対応 追加終了

import jp.co.ntt_f.ops.base.message.eis.AbstractEisMessage;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessageItem;
import jp.co.ntt_f.ops.base.message.eis.items.node.EisMessageId;
import jp.co.ntt_f.ops.base.message.eis.items.node.NodeCommonHeader;
import jp.co.ntt_f.ops.base.message.eis.items.node.TermId;
import jp.co.ntt_f.ops.base.message.eis.items.node.UserKbnCd;
import jp.co.ntt_f.ops.message.eis.node.items.TroubleTermIpAddress;
import jp.co.ntt_f.ops.message.eis.node.items.TroubleTermNm;

/**
 * <p>[概 要] 予備端末切替要求電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/05/12 III-V1-4 対応。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 戸谷 孝太郎
 * @author 2017/05/12 小池 弘幸 III-V1-4 変更
 * @see AbstractNodeMessage
 */
public final class SpareTermChangeRequestMessageBO extends AbstractNodeMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SpareTermChangeRequestMessageBO.java,v 1.2 2017/05/17 04:16:17 h-koike Exp $";

    /**
     * 予備端末切替要求電文のメッセージ ID です。
     */
    public static final EisMessageId MESSAGE_ID = new EisMessageId("JB0003");

    /**
     * 予備端末切替を行う端末の端末管理IDです。
     */
    private TermId spareTermChangeTermId = new TermId();

    /**
     * 予備端末切替を行う端末のユーザ区分CDです。
     */
    private UserKbnCd spareTermChangeUserKbnCd = new UserKbnCd();

    /**
     * 予備端末切替を行うIPアドレスです。
     */
    private TroubleTermIpAddress spareTermChangeIpAddress = new TroubleTermIpAddress();

    /**
     * 予備端末切替を行う端末名称です。
     */
    private TroubleTermNm spareTermChangeTermNm = new TroubleTermNm();

    /**
     * 予備端末の端末管理IDです。
     */
    private TermId spareTermId = new TermId();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] this(<code>null</code>) へ処理を委譲します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SpareTermChangeRequestMessageBO() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 接続パス情報を指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param pathInfo 接続パス情報
     */
    public SpareTermChangeRequestMessageBO(IConnectionPathInfo pathInfo) {
        super(pathInfo);
        setEisMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] 予備端末切替を行う端末の端末管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 予備端末切替を行う端末の端末管理ID
     */
    public TermId getSpareTermChangeTermId() {
        return spareTermChangeTermId;
    }

    /**
     * <p>[概 要] 予備端末切替を行う端末のユーザ区分CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 予備端末切替を行う端末のユーザ区分CD
     */
    public UserKbnCd getSpareTermChangeUserKbnCd() {
        return spareTermChangeUserKbnCd;
    }

    /**
     * <p>[概 要] 予備端末の端末管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 予備端末の端末管理ID
     */
    public TermId getSpareTermId() {
        return spareTermId;
    }

    /**
     * <p>[概 要] 予備端末切替を行うIPアドレスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 予備端末切替を行うIPアドレス
     */
    public TroubleTermIpAddress getSpareTermChangeIpAddress() {
        return spareTermChangeIpAddress;
    }

    /**
     * <p>[概 要] 予備端末切替を行う端末名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 予備端末切替を行う端末名称
     */
    public TroubleTermNm getSpareTermChangeTermNm() {
        return spareTermChangeTermNm;
    }

    /**
     * <p>[概 要] 予備端末切替を行う端末の端末管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSpareTermChangeTermId 予備端末切替を行う端末の端末管理ID
     */
    public void setSpareTermChangeTermId(TermId newSpareTermChangeTermId) {
        spareTermChangeTermId = newSpareTermChangeTermId;
    }

    /**
     * <p>[概 要] 予備端末切替を行う端末のユーザ区分CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSpareTermChangeUserKbnCd 予備端末切替を行う端末のユーザ区分CD
     */
    public void setSpareTermChangeUserKbnCd(UserKbnCd newSpareTermChangeUserKbnCd) {
        spareTermChangeUserKbnCd = newSpareTermChangeUserKbnCd;
    }

    /**
     * <p>[概 要] 予備端末の端末管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSpareTermId 予備端末の端末管理ID
     */
    public void setSpareTermId(TermId newSpareTermId) {
        spareTermId = newSpareTermId;
    }

    /**
     * <p>[概 要] 予備端末切替を行う端末のIPアドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSpareTermChangeIpAddress 予備端末切替を行う端末のIPアドレス
     */
    public void setSpareTermChangeIpAddress(TroubleTermIpAddress newSpareTermChangeIpAddress) {
        spareTermChangeIpAddress = newSpareTermChangeIpAddress;
    }

    /**
     * <p>[概 要] 予備端末切替を行う端末の端末名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSpareTermChangeTermNm 予備端末の端末名称
     */
    public void setSpareTermChangeTermNm(TroubleTermNm newSpareTermChangeTermNm) {
        spareTermChangeTermNm = newSpareTermChangeTermNm;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append(commonHeader.toString());
        sb.append(", spareTermChangeTermId = ");
        sb.append(spareTermChangeTermId.toString());
        sb.append(", spareTermId = ");
        sb.append(spareTermId.toString());
        sb.append(", spareTermChangeUserKbnCd = ");
        sb.append(spareTermChangeUserKbnCd.toString());
        sb.append(", spareTermChangeIpAddress = ");
        sb.append(spareTermChangeIpAddress.toString());
        sb.append(", spareTermChangeTermNm = ");
        sb.append(spareTermChangeTermNm.toString());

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
        return new SpareTermChangeRequestMessageBO(pathInfo);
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
            spareTermChangeTermId,
            spareTermId,
            spareTermChangeUserKbnCd,
            spareTermChangeIpAddress,
            spareTermChangeTermNm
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

        commonHeader = (NodeCommonHeader)items[0];
        spareTermChangeTermId = (TermId)items[1];
        spareTermId = (TermId)items[2];
        spareTermChangeUserKbnCd = (UserKbnCd)items[3];
        spareTermChangeIpAddress = (TroubleTermIpAddress)items[4];
        spareTermChangeTermNm = (TroubleTermNm)items[5];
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
 * $Log: SpareTermChangeRequestMessageBO.java,v $
 * Revision 1.2  2017/05/17 04:16:17  h-koike
 * コーディング完了
 *
 */
