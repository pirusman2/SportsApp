package com.example.sportsapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class SportsAdapter(val sportList: ArrayList<SportsModel>)
    : RecyclerView.Adapter<SportsAdapter.MyViewHolder>()
{
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {

        // create and return a new viewHolder instance for each item
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.card_item_layout,parent,false)
        return MyViewHolder(v)
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        // bind data to view at a specific position based on the item

        holder.sportsImg.setImageResource(sportList[position].sportsImg)
        holder.sportsName.setText(sportList[position].sportName)

    }

    override fun getItemCount(): Int {
        // returns the total number of item in the dataset
        return sportList.size
    }

    inner class MyViewHolder(itemView: View)
        : RecyclerView.ViewHolder(itemView)
    {
        var sportsImg: ImageView
        var sportsName: TextView

        init {

            sportsImg = itemView.findViewById(R.id.imageViewCard)
            sportsName = itemView.findViewById(R.id.textView)
        }

    }

}