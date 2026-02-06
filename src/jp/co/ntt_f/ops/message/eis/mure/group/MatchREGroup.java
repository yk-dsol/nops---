package jp.co.ntt_f.ops.message.eis.mure.group;

import jp.co.ntt_f.ops.base.message.eis.IEisMessageItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractCompositeItem;
import jp.co.ntt_f.ops.message.eis.common.items.REUANo;
import jp.co.ntt_f.ops.message.eis.mure.items.CommStatus;

/**
 * <p>[概 要] 該当ＲＥグループを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] ＭＵＲＥ／ＩＭＲＥからの通知でのみ使用される電文のため、本来の
 *            性質は読み取り専用となります。このため、個別の setter メソッド
 *            については定義を省略しています。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
public final class MatchREGroup extends AbstractCompositeItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MatchREGroup.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ＲＥ・ＵＡ番号です。
     */
    private REUANo reUaNo = REUANo.NULL;

    /**
     * 通信状態です。
     */
    private CommStatus commStatus = CommStatus.NULL;

    /**
     * NULL オブジェクトです。
     */
    static final MatchREGroup NULL = new MatchREGroup();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MatchREGroup() {
        super();
    }

    /**
     * <p>[概 要] 通信状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return commStatus 通信状態
     */
    public CommStatus getCommStatus() {
        return commStatus;
    }

    /**
     * <p>[概 要] 通信状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCommStatus 通信状態
     */
    public void setCommStatus(CommStatus newCommStatus) {
        this.commStatus = newCommStatus;
    }

    /**
     * <p>[概 要] ＲＥ・ＵＡ番号を返します
     * <p>[詳 細] 特にありません。
     * <p>[備 考] 特にありません。
     * @return reUaNo ＲＥ・ＵＡ番号
     */
    public REUANo getReUaNo() {
        return reUaNo;
    }

    /**
     * <p>[概 要] ＲＥ・ＵＡ番号を設定します
     * <p>[詳 細] 特にありません。
     * <p>[備 考] 特にありません。
     * @param newReUaNo ＲＥ・ＵＡ番号
     */
    public void setReUaNo(REUANo newReUaNo) {
        this.reUaNo = newReUaNo;
    }
    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractCompositeItem newInstance() {
        return new MatchREGroup();
    }

    /**
     * <p>[概 要] この電文オブジェクトのフォーマット情報を生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return この電文オブジェクトのフォーマット情報
     */
    protected IEisMessageItem[] getFormat() {
        return new IEisMessageItem[] {
                reUaNo,
                commStatus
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
        reUaNo = (REUANo) items[0];
        commStatus = (CommStatus)items[1];
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("{reUaNo = ");
        sb.append(reUaNo);
        sb.append(", commStatus = ");
        sb.append(commStatus);
        sb.append("}");

        return sb.toString();
    }

}

/*
 * $Log: MatchREGroup.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
