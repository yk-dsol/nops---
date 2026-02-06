package jp.co.ntt_f.ops.client.common.gui.menu;


/**
 * <p>[概 要] 作業警報判別機能受取パラメータを表現するインターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8</p>
 * <p>[履 歴] 2020/02/04 III-V2-1 新規</p>
 * <p>Copyright(c) 2020 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 2020/02/04 鈴木 蒼也 III-V2-1 新規
 */
public interface IWorkAlarmJudgeCP {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id$";

    /**
     * <p>[概 要] 外部システムを URL 起動処理の例外及びエラーを通知する対象を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 外部システムを URL 起動処理の例外及びエラーを通知する対象
     */
    IExternalSystemUrlCallBack getExternalSystemUrlCallBack();

    /**
     * <p>[概 要] 東西OPC識別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西OPC識別CD
     */
    String getOpcsbtCd();

    /**
     * <p>[概 要] 警報IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報ID
     */
    long getKeihoId();

}


/*
 * $Log$
 */