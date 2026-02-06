package jp.co.ntt_f.ops.message.eis.mure.group;

import java.io.ByteArrayInputStream;
import jp.co.ntt_f.ops.base.message.eis.IEisMessageItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractCompositeItem;
import jp.co.ntt_f.ops.message.eis.mure.items.KizokuFlg;
import jp.co.ntt_f.ops.message.eis.mure.items.OpeStatInfo;
import jp.co.ntt_f.ops.message.eis.mure.items.SikibetuFlg;
import jp.co.ntt_f.ops.message.eis.mure.items.SouchiNo;


/**
 * <p>[概 要] 運転状態情報グループを表現します。</p>
 * <p>[詳 細] 運転状態情報応答電文のフォーマットにおいて、継続フラグ以降の項目を集約します。
 *            この電文項目で入力ストリームから電文項目を生成する際のフォーマットの
 *            差異を吸収します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 */
public final class OpeStatInfoGroup extends AbstractCompositeItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatInfoGroup.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * Null オブジェクトです。
     */
    public static final OpeStatInfoGroup NULL = new OpeStatInfoGroup();

    /**
     * 継続フラグです。
     */
    private KizokuFlg kizokuFlg = KizokuFlg.NULL;

    /**
     * 識別フラグです。
     */
    private SikibetuFlg sikibetuFlg = SikibetuFlg.NULL;

    /**
     * 装置番号です。
     */
    private SouchiNo souchiNo = SouchiNo.NULL;

    /**
     * 運転状態情報です。
     */
    private OpeStatInfo opeStatInfo = OpeStatInfo.NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeStatInfoGroup() {
    }

    /**
     * <p>[概 要] 継続フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 継続フラグ
     */
    public KizokuFlg getKizokuFlg() {
        return kizokuFlg;
    }

    /**
     * <p>[概 要] 識別フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 識別フラグ
     */
    public SikibetuFlg getSikibetuFlg() {
        return sikibetuFlg;
    }

    /**
     * <p>[概 要] 装置番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置番号
     */
    public SouchiNo getSouchiNo() {
        return souchiNo;
    }

    /**
     * <p>[概 要] 運転状態情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態情報
     */
    public OpeStatInfo getOpeStatInfo() {
        return opeStatInfo;
    }

    /**
     * <p>[概 要] 入力ストリームの内容からこのクラスのインスタンスを生成します。</p>
     * <p>[詳 細] (以下を参照)
     * <ol type="1">
     * <li>継続フラグの新しいインスタンスを生成します。</li>
     * <li>継続フラグがフォーマット 2 の形式だった場合は、識別フラグと装置番号の新しい
     *     インスタンスを生成します。</li>
     * <li>継続フラグがフォーマット 1 の形式だった場合は、識別フラグと装置番号については
     *     新しいインスタンスを生成せず、Null オブジェクトをそのまま使用します。</li>
     * <li>診断情報の新しいインスタンスを生成します。</li>
     * <li>このクラスの新しいインスタンスを生成します。</li>
     * <li>このクラスの新しいインスタンスの updateItemReferences メソッドを実行します。
     *     個々の電文項目オブジェクトのインスタンスについては上記で生成した新しい
     *     電文項目のインスタンスとなります。</li>
     * </ol>
     * <p>[備 考] 特にありません。</p>
     * @param in 入力ストリーム
     * @return このクラスの新しいインスタンス
     */
    public IEisMessageItem createItem(ByteArrayInputStream in) {

        KizokuFlg newKizokuFlg = (KizokuFlg) KizokuFlg.NULL.createItem(in);
        if (newKizokuFlg.getValue() == null) {
            OpeStatInfoGroup newOpeStatInfoGroup = null;
            return newOpeStatInfoGroup;
        }
        if (!newKizokuFlg.isValid()) {
            throw new IllegalArgumentException();
        }
        IEisMessageItem newSikibetuFlg = SikibetuFlg.NULL;
        IEisMessageItem newSouchiNo = SouchiNo.NULL;
        if (newKizokuFlg.isFormat2()) {
            newSikibetuFlg = newSikibetuFlg.createItem(in);
            newSouchiNo = newSouchiNo.createItem(in);
        }
        IEisMessageItem newOpeStatInfo = OpeStatInfo.NULL.createItem(in);
        IEisMessageItem[] newItems = new IEisMessageItem[] {
                        newKizokuFlg,
                        newSikibetuFlg,
                        newSouchiNo,
                        newOpeStatInfo};
        OpeStatInfoGroup newOpeStatInfoGroup = (OpeStatInfoGroup) newInstance();
        newOpeStatInfoGroup.updateItemReferences(newItems);
        return newOpeStatInfoGroup;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append("{");
        sb.append("kizokuFlg = ");
        sb.append(kizokuFlg);
        if (kizokuFlg.isFormat2()) {
            sb.append(", sikibetuFlg = ");
            sb.append(sikibetuFlg);
            sb.append(", souchiNo = ");
            sb.append(souchiNo);
        }
        sb.append(", opeStatInfo = ");
        sb.append(opeStatInfo);
        sb.append("}");
        return new String(sb);
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractCompositeItem newInstance() {
        return new OpeStatInfoGroup();
    }

    /**
     * <p>[概 要] この電文項目オブジェクトのフォーマット情報を生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return この電文項目オブジェクトのフォーマット情報
     */
    protected IEisMessageItem[] getFormat() {
        return new IEisMessageItem[]
            {kizokuFlg, sikibetuFlg, souchiNo, opeStatInfo};
    }

    /**
     * <p>[概 要] フォーマット情報に従って生成された電文項目オブジェクトの参照を
     *            更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param items 新しく生成された電文項目オブジェクトの配列
     */
    protected void updateItemReferences(IEisMessageItem[] items) {
        kizokuFlg = (KizokuFlg) items[0];
        sikibetuFlg = (SikibetuFlg) items[1];
        souchiNo = (SouchiNo) items[2];
        opeStatInfo = (OpeStatInfo) items[3];
    }
}
/*
 * $Log: OpeStatInfoGroup.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
