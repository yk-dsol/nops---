package jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatsel;



/**
 * <p>[概 要] 削除対象フラグ更新要求電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public final class DelTaishoFlgUpdReqMsgBO extends AbstractEquipStatSelRequestMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DelTaishoFlgUpdReqMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ビルＩＤです。
     */
    private String billId;

    /**
     * スナップグループ管理ＩＤです。
     */
    private long snapGId;

    /**
     * 保護区分です。
     */
    private int hogoKbn;

    /**
     * スナップ種別です。
     */
    private String snapSbt;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     */
    public DelTaishoFlgUpdReqMsgBO() {

    }


    /**
     * <p>[概 要] ビルＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public String getBillId() {

        return billId;
    }


    /**
     * <p>[概 要] スナップグループ管理ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return スナップグループ管理ＩＤ
     */
    public long getSnapGId() {

        return snapGId;
    }


    /**
     * <p>[概 要] 保護区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保護区分
     */
    public int getHogoKbn() {

        return hogoKbn;
    }


    /**
     * <p>[概 要] スナップ種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return スナップ種別
     */
    public String getSnapSbt() {

        return snapSbt;
    }


    /**
     * <p>[概 要] 削除対象フラグ更新結果電文のインスタンスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 削除対象フラグ更新結果電文
     */
    public AbstractEquipStatSelResponseMsgBO getResponseMessage() {

        return new DelTaishoFlgUpdRsltMsgBO(this);
    }


    /**
     * <p>[概 要] ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルＩＤ
     */
    public void setBillId(String newBillId) {

        this.billId = newBillId;
    }


    /**
     * <p>[概 要] スナップグループ管理ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSnapGId スナップグループ管理ＩＤ
     */
    public void setSnapGId(long newSnapGId) {

        this.snapGId = newSnapGId;
    }


    /**
     * <p>[概 要] 保護区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHogoKbn 保護区分
     */
    public void setHogoKbn(int newHogoKbn) {

        this.hogoKbn = newHogoKbn;
    }


    /**
     * <p>[概 要] スナップ種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSnapSbt スナップ種別
     */
    public void setSnapSbt(String newSnapSbt) {

        this.snapSbt = newSnapSbt;
    }


    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] "name = value, name = value, ..." の書式で全てのパラメータの内容を
     *            書式編集した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer(super.toString());
        // ビルＩＤ
        sb.append(", billId = ");
        sb.append(billId);
        // スナップグループ管理ＩＤ
        sb.append(", snapGId = ");
        sb.append(snapGId);
        // 保護区分
        sb.append(", hogoKbn = ");
        sb.append(hogoKbn);
        // スナップ種別
        sb.append(", snapSbt = ");
        sb.append(snapSbt);

        return sb.toString();
    }

}

/*
 * $Log: DelTaishoFlgUpdReqMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */