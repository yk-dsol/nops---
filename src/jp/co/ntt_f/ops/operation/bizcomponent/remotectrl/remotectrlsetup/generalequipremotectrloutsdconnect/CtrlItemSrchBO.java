package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.generalequipremotectrloutsdconnect;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 制御項目取得の検索条件格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public class CtrlItemSrchBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CtrlItemSrchBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 要求管理ＩＤです。
     */
    private long youkyukId = 0;

    /**
     * 制御・リレー番号です。
     */
    private int seigyoRelayNo = 0;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CtrlItemSrchBO() {

    }


    /**
     * <p>[概 要] 要求管理ＩＤ を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求管理ＩＤ
     */
    public long getYoukyukId() {

        return youkyukId;
    }


    /**
     * <p>[概 要] 制御・リレー番号 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御・リレー番号
     */
    public int getSeigyoRelayNo() {

        return seigyoRelayNo;
    }


    /**
     * <p>[概 要] 要求管理ＩＤ を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYoukyukId 要求管理ＩＤ
     */
    public void setYoukyukId(long newYoukyukId) {

        this.youkyukId = newYoukyukId;
    }


    /**
     * <p>[概 要] 制御・リレー番号 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSeigyoRelayNo 制御・リレー番号
     */
    public void setSeigyoRelayNo(int newSeigyoRelayNo) {

        this.seigyoRelayNo = newSeigyoRelayNo;
    }

}

/*
 * $Log: CtrlItemSrchBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

