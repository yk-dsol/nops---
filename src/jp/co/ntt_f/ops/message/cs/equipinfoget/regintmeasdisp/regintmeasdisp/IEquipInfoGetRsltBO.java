package jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 設備情報取得処理結果を表現するインターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/25 伊藤正顕 CWK2-0075SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/04/25 伊藤正顕 CWK2-0075SP 故障改修
 */
public interface IEquipInfoGetRsltBO extends IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IEquipInfoGetRsltBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";


    /**
     * <p>[概 要] 設備状態情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEquipStatInfoBO 設備状態情報
     */
    void setEquipStatInfoBO(EquipStatInfoBO[] newEquipStatInfoBO);


    /**
     * <p>[概 要] 設備詳細情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0075SP対応により追加。</p>
     * @param newEquipDetailInfoBO 設備詳細情報
     */
    void setEquipDetailInfoBO(EquipDetailInfoBO[] newEquipDetailInfoBO);


    /**
     * <p>[概 要] 設備変更有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0075SP対応により追加。</p>
     * @return 設備変更有無フラグ
     */
    boolean isEquipChangeFlg();
}

/*
 * $Log: IEquipInfoGetRsltBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */